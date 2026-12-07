package dev.killfx;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Kill FX: kill effects, popup and streaks. Settings panel opens with J (rebindable). */
public class KillFxClient implements ClientModInitializer {
    public static final Logger LOG = LoggerFactory.getLogger("killfx");
    public static KeyMapping OPEN;

    @Override
    @SuppressWarnings("deprecation")
    public void onInitializeClient() {
        Config.load();

        OPEN = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.killfx.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_J, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (OPEN.consumeClick()) {
                mc.setScreen(new KillScreen(mc.screen));
            }
            KillTracker.tick(mc);
        });

        // Remember who you hit; the kill is credited when that target dies shortly after.
        AttackEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            if (level.isClientSide() && player == Minecraft.getInstance().player && entity instanceof LivingEntity le) {
                KillTracker.hit(le);
            }
            return InteractionResult.PASS;
        });

        HudRenderCallback.EVENT.register((g, tick) -> KillHud.render(g));

        ClientLifecycleEvents.CLIENT_STOPPING.register(mc -> Config.save());
    }
}
