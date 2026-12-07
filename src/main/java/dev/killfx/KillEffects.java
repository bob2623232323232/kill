package dev.killfx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/** The kill effects: particle bursts and sounds spawned at the spot where the target died. */
public final class KillEffects {
    public record Def(String name, String blurb, int c1, int c2, boolean random, Object[] parts) {
        Def(String name, String blurb, int c1, int c2) { this(name, blurb, c1, c2, false, null); }
        Def(String name, String blurb, int c1, int c2, boolean random) { this(name, blurb, c1, c2, random, null); }
    }

    /** One particle layer of a recipe effect. */
    record Layer(ParticleOptions t, int shape, int count, double speed, int delay) {}

    /** One sound of a recipe effect. */
    record Snd(Object ev, float vol, float pitch, int delay) {}

    static final int BURST = 0, RING = 1, RISE = 2, BOLT = 3, SPIRAL = 4, IMPLODE = 5, FOUNTAIN = 6, COLUMN = 7, POINT = 8;

    /** Index of the Random slot (it stays at 9 so older saved settings keep working). */
    public static final int RANDOM_IDX = 9;

    private static final Def[] BASE_DEFS = {
            new Def("Blast", "A big fiery explosion with smoke and a boom.", 0xFFFF7A1A, 0xFFFFC53D),
            new Def("Fireworks", "They burst into a double firework.", 0xFFF472B6, 0xFF67E8F9),
            new Def("Soul Release", "Souls drift up out of the body.", 0xFF2DD4BF, 0xFF0EA5E9),
            new Def("Lightning", "A bolt of sparks strikes down with thunder.", 0xFFFDE047, 0xFF93C5FD),
            new Def("Totem Pop", "A confetti burst like popping a totem.", 0xFF4ADE80, 0xFFFACC15),
            new Def("Ender Vanish", "They get sucked away in purple portal smoke.", 0xFFA855F7, 0xFFF0ABFC),
            new Def("Shatter", "They shatter into glittering shards.", 0xFFBAE6FD, 0xFFFFFFFF),
            new Def("Inferno", "Lava, flames and a deep rumbling blast.", 0xFFEF4444, 0xFFFB923C),
            new Def("Sonic Boom", "Warden style: charge-up, boom beam, sculk shockwave.", 0xFF22D3EE, 0xFFE0F2FE),
            new Def("Random", "A different effect every kill.", 0xFFE5E7EB, 0xFF9CA3AF, true),
    };

    /** The 10 original effects followed by the 50 recipe effects (see NewEffects). */
    public static final Def[] DEFS = concat(BASE_DEFS, NewEffects.build());

    private static Def[] concat(Def[] a, Def[] b) {
        Def[] o = java.util.Arrays.copyOf(a, a.length + b.length);
        System.arraycopy(b, 0, o, a.length, b.length);
        return o;
    }

    private static final Random R = new Random();
    private static final double[] MUL = {0.5, 1.0, 2.0};

    private static final class Task {
        final long at; final ClientLevel level; final Runnable run;
        Task(long at, ClientLevel level, Runnable run) { this.at = at; this.level = level; this.run = run; }
    }

    private static final List<Task> TASKS = new ArrayList<>();
    private static long clock = 0;

    private KillEffects() {}

    /** Runs delayed parts of effects (second firework burst, lightning flash...). */
    public static void tick(Minecraft mc) {
        clock++;
        if (TASKS.isEmpty()) return;
        Iterator<Task> it = TASKS.iterator();
        List<Task> due = new ArrayList<>();
        while (it.hasNext()) {
            Task t = it.next();
            if (t.level != mc.level) it.remove();
            else if (clock >= t.at) { it.remove(); due.add(t); }
        }
        for (Task t : due) t.run.run();
    }

    private static void later(ClientLevel l, int ticks, Runnable r) {
        TASKS.add(new Task(clock + ticks, l, r));
    }

    // ---------- helpers ----------
    private static int n(int base, double m) { return Math.max(1, (int) Math.round(base * m)); }

    private static void p(ClientLevel l, ParticleOptions t, double x, double y, double z, double vx, double vy, double vz) {
        l.addParticle(t, x, y, z, vx, vy, vz);
    }

    /** Particles flying out in every direction. */
    private static void sphere(ClientLevel l, ParticleOptions t, double x, double y, double z, int count, double speed) {
        for (int i = 0; i < count; i++) {
            double a = R.nextGaussian(), b = R.nextGaussian(), c = R.nextGaussian();
            double len = Math.sqrt(a * a + b * b + c * c);
            if (len < 1e-4) continue;
            double s = speed * (0.4 + R.nextDouble() * 0.6) / len;
            p(l, t, x, y, z, a * s, b * s, c * s);
        }
    }

    /** Flat ring of particles flying outward. */
    private static void ring(ClientLevel l, ParticleOptions t, double x, double y, double z, int count, double speed) {
        for (int i = 0; i < count; i++) {
            double a = Math.PI * 2 * i / count;
            p(l, t, x, y, z, Math.cos(a) * speed, 0.02, Math.sin(a) * speed);
        }
    }

    /** Particles spawned around the spot that drift upwards. */
    private static void rise(ClientLevel l, ParticleOptions t, double x, double y, double z, int count, double radius, double height, double vy) {
        for (int i = 0; i < count; i++) {
            p(l, t, x + (R.nextDouble() - 0.5) * 2 * radius, y + R.nextDouble() * height, z + (R.nextDouble() - 0.5) * 2 * radius,
                    (R.nextDouble() - 0.5) * 0.02, vy * (0.6 + R.nextDouble() * 0.8), (R.nextDouble() - 0.5) * 0.02);
        }
    }

    /** The sound constants are Holders in 1.21.11; this accepts either form. */
    private static SoundEvent unwrap(Object o) {
        return o instanceof Holder<?> h ? (SoundEvent) h.value() : (SoundEvent) o;
    }

    public static SoundEvent sound(Object o) { return unwrap(o); }

    private static void snd(ClientLevel l, double x, double y, double z, Object ev, float vol, float pitch) {
        if (!Config.sound || Config.volume <= 0) return;
        l.playLocalSound(x, y, z, unwrap(ev), SoundSource.PLAYERS, vol * Config.volume / 100f, pitch, false);
    }

    /** The effect at a config index: a preset, or one of the user's custom effects. */
    public static Def def(int idx) {
        if (idx < DEFS.length) return DEFS[Math.max(0, idx)];
        int c = idx - DEFS.length;
        if (c >= Config.customs.size()) return DEFS[0];
        Custom u = Config.customs.get(c);
        int c1 = Custom.PCOL[u.a], c2 = Custom.PCOL[u.b > 0 ? u.b : u.a];
        return new Def(u.name(), "Your custom effect.", c1, c2);
    }

    /** Picks a real effect (never the Random slot) from presets and customs. */
    public static int pickRandom() {
        int r = R.nextInt(DEFS.length - 1 + Config.customs.size());
        if (r < DEFS.length - 1) return r >= RANDOM_IDX ? r + 1 : r;
        return r + 1;
    }

    /** Plays whatever Config.effect points at (resolving Random). */
    public static void playSelected(ClientLevel l, double x, double y, double z, double h) {
        int idx = Config.effect;
        if (def(idx).random()) idx = pickRandom();
        play(idx, l, x, y, z, h);
    }

    private static void playCustom(Custom u, ClientLevel l, double x, double y, double z, double h) {
        double m = MUL[Math.max(0, Math.min(2, Config.intensity))];
        double cy = y + h * 0.5;
        int count = n(Custom.AMOUNT_N[u.amount], m);
        double sp = Custom.SPEED_V[u.speed];
        for (int k = 0; k < 2; k++) {
            int pi = k == 0 ? u.a : u.b;
            if (pi <= 0) continue;
            ParticleOptions t = Custom.PARTS[pi];
            switch (u.shape) {
                case 0 -> sphere(l, t, x, cy, z, count, sp);
                case 1 -> ring(l, t, x, cy, z, count, sp);
                case 2 -> rise(l, t, x, y, z, count, 0.4, h, sp * 0.4);
                default -> {
                    for (int i = 0; i < count; i++) {
                        p(l, t, x + (R.nextDouble() - 0.5) * 0.4, cy + R.nextDouble() * 12, z + (R.nextDouble() - 0.5) * 0.4, 0, -sp * 0.3, 0);
                    }
                }
            }
        }
        if (u.sound > 0) snd(l, x, cy, z, Custom.SOUNDS[u.sound], 1.0f, Custom.PITCH_V[u.pitch]);
    }

    // ---------- effects ----------
    public static void play(int idx, ClientLevel l, double x, double y, double z, double h) {
        if (idx >= DEFS.length) {
            int c = idx - DEFS.length;
            if (c < Config.customs.size()) playCustom(Config.customs.get(c), l, x, y, z, h);
            return;
        }
        Def d = DEFS[Math.max(0, idx)];
        if (d.parts() != null) playRecipe(d, l, x, y, z, h);
        else playBuiltin(idx, l, x, y, z, h);
    }

    /** Plays a data-driven effect: its particle layers and sounds, each with an optional tick delay. */
    private static void playRecipe(Def d, ClientLevel l, double x, double y, double z, double h) {
        double m = MUL[Math.max(0, Math.min(2, Config.intensity))];
        double cy = y + h * 0.5;
        for (Object o : d.parts()) {
            Runnable r;
            int delay;
            if (o instanceof Layer ly) {
                r = () -> layer(l, ly, x, y, z, h, m);
                delay = ly.delay();
            } else if (o instanceof Snd s) {
                r = () -> snd(l, x, cy, z, s.ev(), s.vol(), s.pitch());
                delay = s.delay();
            } else continue;
            if (delay <= 0) r.run(); else later(l, delay, r);
        }
    }

    private static void layer(ClientLevel l, Layer ly, double x, double y, double z, double h, double m) {
        ParticleOptions t = ly.t();
        double cy = y + h * 0.5, sp = ly.speed();
        int cnt = n(ly.count(), m);
        switch (ly.shape()) {
            case RING -> ring(l, t, x, cy, z, cnt, sp);
            case RISE -> rise(l, t, x, y, z, cnt, 0.4, h, sp);
            case BOLT -> {
                for (int i = 0; i < cnt; i++)
                    p(l, t, x + (R.nextDouble() - 0.5) * 0.4, cy + R.nextDouble() * 12, z + (R.nextDouble() - 0.5) * 0.4, 0, -sp, 0);
            }
            case SPIRAL -> {
                for (int i = 0; i < cnt; i++) {
                    double f = i / (double) cnt, ang = f * Math.PI * 6;
                    p(l, t, x + Math.cos(ang) * 0.6, y + f * (h + 0.6), z + Math.sin(ang) * 0.6,
                            -Math.sin(ang) * sp * 0.3, sp * 0.12, Math.cos(ang) * sp * 0.3);
                }
            }
            case IMPLODE -> implode(l, t, x, cy, z, cnt, 2.2, sp);
            case FOUNTAIN -> {
                for (int i = 0; i < cnt; i++) {
                    double a = R.nextDouble() * Math.PI * 2, s = R.nextDouble() * sp * 0.5;
                    p(l, t, x, y + 0.3, z, Math.cos(a) * s, sp * (0.8 + R.nextDouble() * 0.6), Math.sin(a) * s);
                }
            }
            case COLUMN -> {
                for (int i = 0; i < cnt; i++)
                    p(l, t, x + (R.nextDouble() - 0.5) * 0.3, y + R.nextDouble() * 1.5, z + (R.nextDouble() - 0.5) * 0.3, 0, sp * (0.6 + R.nextDouble() * 0.8), 0);
            }
            case POINT -> {
                for (int i = 0; i < cnt; i++)
                    p(l, t, x + (R.nextDouble() - 0.5) * 0.5, cy + (R.nextDouble() - 0.5) * 0.5, z + (R.nextDouble() - 0.5) * 0.5, 0, 0, 0);
            }
            default -> sphere(l, t, x, cy, z, cnt, sp);
        }
    }

    /** Particles that start on a shell around the spot and fly inward. */
    private static void implode(ClientLevel l, ParticleOptions t, double x, double y, double z, int count, double radius, double speed) {
        for (int i = 0; i < count; i++) {
            double a = R.nextGaussian(), b = R.nextGaussian(), c = R.nextGaussian();
            double len = Math.sqrt(a * a + b * b + c * c);
            if (len < 1e-4) continue;
            a /= len; b /= len; c /= len;
            double r = radius * (0.6 + R.nextDouble() * 0.4);
            p(l, t, x + a * r, y + b * r, z + c * r, -a * speed * 0.35, -b * speed * 0.35, -c * speed * 0.35);
        }
    }

    private static void playBuiltin(int idx, ClientLevel l, double x, double y, double z, double h) {
        double m = MUL[Math.max(0, Math.min(2, Config.intensity))];
        double cy = y + h * 0.5;
        switch (idx) {
            case 0 -> { // Blast
                p(l, ParticleTypes.EXPLOSION_EMITTER, x, cy, z, 0, 0, 0);
                sphere(l, ParticleTypes.EXPLOSION, x, cy, z, n(14, m), 0.35);
                sphere(l, ParticleTypes.FLAME, x, cy, z, n(40, m), 0.45);
                sphere(l, ParticleTypes.LARGE_SMOKE, x, cy, z, n(24, m), 0.25);
                sphere(l, ParticleTypes.SMOKE, x, cy, z, n(30, m), 0.3);
                snd(l, x, cy, z, SoundEvents.GENERIC_EXPLODE, 1.0f, 0.9f);
                later(l, 4, () -> sphere(l, ParticleTypes.LAVA, x, cy, z, n(10, m), 0.4));
            }
            case 1 -> { // Fireworks
                sphere(l, ParticleTypes.FIREWORK, x, cy, z, n(60, m), 0.4);
                ring(l, ParticleTypes.END_ROD, x, cy, z, n(30, m), 0.3);
                snd(l, x, cy, z, SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 1.0f);
                later(l, 6, () -> {
                    sphere(l, ParticleTypes.FIREWORK, x, cy + 0.8, z, n(50, m), 0.5);
                    sphere(l, ParticleTypes.END_ROD, x, cy + 0.8, z, n(20, m), 0.35);
                    snd(l, x, cy, z, SoundEvents.FIREWORK_ROCKET_BLAST, 0.9f, 1.2f);
                });
            }
            case 2 -> { // Soul Release
                rise(l, ParticleTypes.SOUL, x, y, z, n(26, m), 0.4, h, 0.07);
                rise(l, ParticleTypes.SOUL_FIRE_FLAME, x, y, z, n(30, m), 0.35, h, 0.1);
                sphere(l, ParticleTypes.SOUL, x, cy, z, n(10, m), 0.12);
                snd(l, x, cy, z, SoundEvents.EXPERIENCE_ORB_PICKUP, 0.8f, 0.6f);
                snd(l, x, cy, z, SoundEvents.ENDERMAN_TELEPORT, 0.35f, 1.6f);
            }
            case 3 -> { // Lightning
                for (int i = 0; i < n(30, m); i++) {
                    p(l, ParticleTypes.END_ROD, x + (R.nextDouble() - 0.5) * 0.3, cy + R.nextDouble() * 14, z + (R.nextDouble() - 0.5) * 0.3, 0, -0.05, 0);
                }
                sphere(l, ParticleTypes.ELECTRIC_SPARK, x, cy, z, n(40, m), 0.6);
                sphere(l, ParticleTypes.CRIT, x, cy, z, n(20, m), 0.5);
                snd(l, x, cy, z, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.8f, 1.1f);
                later(l, 3, () -> sphere(l, ParticleTypes.ELECTRIC_SPARK, x, cy, z, n(30, m), 0.7));
            }
            case 4 -> { // Totem Pop
                sphere(l, ParticleTypes.TOTEM_OF_UNDYING, x, cy, z, n(50, m), 0.6);
                rise(l, ParticleTypes.TOTEM_OF_UNDYING, x, y, z, n(20, m), 0.4, h, 0.3);
                snd(l, x, cy, z, SoundEvents.TOTEM_USE, 0.8f, 1.0f);
            }
            case 5 -> { // Ender Vanish
                rise(l, ParticleTypes.PORTAL, x, y, z, n(60, m), 0.5, h, 0.4);
                sphere(l, ParticleTypes.REVERSE_PORTAL, x, cy, z, n(30, m), 0.2);
                sphere(l, ParticleTypes.PORTAL, x, cy, z, n(30, m), 0.5);
                snd(l, x, cy, z, SoundEvents.ENDERMAN_TELEPORT, 1.0f, 0.7f);
            }
            case 6 -> { // Shatter
                sphere(l, ParticleTypes.ENCHANTED_HIT, x, cy, z, n(60, m), 0.5);
                sphere(l, ParticleTypes.CRIT, x, cy, z, n(40, m), 0.6);
                sphere(l, ParticleTypes.END_ROD, x, cy, z, n(15, m), 0.25);
                snd(l, x, cy, z, SoundEvents.GLASS_BREAK, 1.0f, 1.2f);
            }
            case 7 -> { // Inferno
                rise(l, ParticleTypes.LAVA, x, y, z, n(30, m), 0.5, h, 0.2);
                sphere(l, ParticleTypes.FLAME, x, cy, z, n(50, m), 0.4);
                sphere(l, ParticleTypes.LARGE_SMOKE, x, cy, z, n(20, m), 0.2);
                p(l, ParticleTypes.EXPLOSION, x, cy, z, 0, 0, 0);
                snd(l, x, cy, z, SoundEvents.GENERIC_EXPLODE, 0.9f, 0.6f);
            }
            case 8 -> { // Sonic Boom, warden style: charge-up, boom beam, sculk shockwave
                snd(l, x, cy, z, SoundEvents.WARDEN_SONIC_CHARGE, 0.8f, 1.6f);
                implode(l, ParticleTypes.SCULK_SOUL, x, cy, z, n(40, m), 2.4, 0.5);
                rise(l, ParticleTypes.SCULK_SOUL, x, y, z, n(14, m), 0.4, h, 0.06);
                later(l, 5, () -> {
                    p(l, ParticleTypes.SONIC_BOOM, x, cy, z, 0, 0, 0);
                    double[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
                    for (double[] d : dirs) p(l, ParticleTypes.SONIC_BOOM, x + d[0] * 1.6, cy, z + d[1] * 1.6, 0, 0, 0);
                    later(l, 2, () -> { for (double[] d : dirs) p(l, ParticleTypes.SONIC_BOOM, x + d[0] * 3.2, cy, z + d[1] * 3.2, 0, 0, 0); });
                    ring(l, ParticleTypes.SCULK_SOUL, x, y + 0.2, z, n(50, m), 0.3);
                    ring(l, ParticleTypes.SCULK_SOUL, x, cy, z, n(50, m), 0.45);
                    ring(l, ParticleTypes.SCULK_SOUL, x, y + h, z, n(50, m), 0.3);
                    sphere(l, ParticleTypes.SCULK_CHARGE_POP, x, cy, z, n(40, m), 0.5);
                    snd(l, x, cy, z, SoundEvents.WARDEN_SONIC_BOOM, 1.0f, 1.0f);
                });
                later(l, 9, () -> {
                    ring(l, ParticleTypes.SCULK_SOUL, x, cy, z, n(60, m), 0.7);
                    ring(l, ParticleTypes.CLOUD, x, cy, z, n(30, m), 0.6);
                    rise(l, ParticleTypes.SCULK_SOUL, x, y, z, n(20, m), 0.5, h, 0.1);
                });
            }
            default -> { }
        }
    }
}
