package dev.killfx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/** Credits kills: remembers entities you hit and fires the effect when one of them dies. */
public final class KillTracker {
    private static final class Hit {
        final LivingEntity entity;
        long tick;
        Hit(LivingEntity e, long t) { entity = e; tick = t; }
    }

    private static final Map<Integer, Hit> HITS = new HashMap<>();
    private static long now = 0;
    private static long lastKill = -1_000_000;
    private static int streak = 0;
    private static Object lastLevel;

    private KillTracker() {}

    public static int streak() {
        return now - lastKill > Config.streakSecs * 20L ? 0 : streak;
    }

    private static boolean wanted(LivingEntity e) {
        if (e instanceof ArmorStand) return false;
        boolean player = e instanceof Player;
        return switch (Config.targets) {
            case 0 -> player;
            case 1 -> !player;
            default -> true;
        };
    }

    public static void hit(LivingEntity e) {
        Minecraft mc = Minecraft.getInstance();
        if (e == mc.player || e.isDeadOrDying() || !wanted(e)) return;
        Hit h = HITS.get(e.getId());
        if (h == null) HITS.put(e.getId(), new Hit(e, now));
        else h.tick = now;
    }

    private static net.minecraft.client.gui.screens.Screen reopen;
    private static long playAt, reopenAt;

    /** Closes the panel, plays the selected effect, then brings the panel back a moment later. */
    public static void previewAndReopen(Minecraft mc, net.minecraft.client.gui.screens.Screen panel) {
        if (mc.level == null || mc.player == null) { preview(mc); return; }
        reopen = panel;
        playAt = now + 6;
        reopenAt = now + 70;
        mc.setScreen(null);
    }

    public static void tick(Minecraft mc) {
        now++;
        KillEffects.tick(mc);
        if (reopen != null) {
            if (mc.level == null || mc.screen != null) reopen = null; // something else took over, so don't pop the panel up
            else {
                if (playAt > 0 && now >= playAt) { playAt = 0; preview(mc); }
                if (now >= reopenAt) { var s = reopen; reopen = null; mc.setScreen(s); }
            }
        }
        if (mc.level == null) {
            HITS.clear();
            lastLevel = null;
            return;
        }
        if (mc.level != lastLevel) {
            HITS.clear();
            lastLevel = mc.level;
        }
        long window = Config.creditSecs * 20L;
        Iterator<Map.Entry<Integer, Hit>> it = HITS.entrySet().iterator();
        while (it.hasNext()) {
            Hit h = it.next().getValue();
            if (now - h.tick > window || h.entity.isRemoved() && !h.entity.isDeadOrDying()) {
                it.remove();
            } else if (h.entity.isDeadOrDying()) {
                it.remove();
                kill(mc, h.entity);
            }
        }
    }

    private static void kill(Minecraft mc, LivingEntity e) {
        if (mc.level == null) return;
        Config.kills++;
        streak = now - lastKill > Config.streakSecs * 20L ? 1 : streak + 1;
        lastKill = now;
        if (streak > Config.bestStreak) Config.bestStreak = streak;

        KillEffects.playSelected(mc.level, e.getX(), e.getY(), e.getZ(), e.getBbHeight());
        KillHud.show(e.getName().getString(), streak);
    }

    /** Plays the selected effect a few blocks in front of you. */
    public static void preview(Minecraft mc) {
        if (mc.level == null || mc.player == null) {
            KillHud.show("Preview", Math.max(1, streak()));
            return;
        }
        double yaw = Math.toRadians(mc.player.getYRot()), pitch = Math.toRadians(mc.player.getXRot());
        double lx = -Math.sin(yaw) * Math.cos(pitch), ly = -Math.sin(pitch), lz = Math.cos(yaw) * Math.cos(pitch);
        double ex = mc.player.getX(), ey = mc.player.getEyeY(), ez = mc.player.getZ();
        KillEffects.playSelected(mc.level, ex + lx * 4, ey - 1.2 + ly * 4, ez + lz * 4, 1.8);
        KillHud.show("Preview", 1);
    }
}
