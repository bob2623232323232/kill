package dev.killfx;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvents;

import static net.minecraft.core.particles.ParticleTypes.*;

/**
 * 50 extra kill effects. Each one is a recipe: a list of particle layers (shape, amount, speed, delay in ticks)
 * and sounds, played by KillEffects.playRecipe. Sizes scale with the Low / Medium / High setting.
 */
final class NewEffects {
    private NewEffects() {}

    // ---- layer helpers (the last number is an optional delay in ticks) ----
    private static KillEffects.Layer burst(ParticleOptions t, int n, double sp) { return burst(t, n, sp, 0); }
    private static KillEffects.Layer burst(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.BURST, n, sp, d); }
    private static KillEffects.Layer ring(ParticleOptions t, int n, double sp) { return ring(t, n, sp, 0); }
    private static KillEffects.Layer ring(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.RING, n, sp, d); }
    private static KillEffects.Layer rise(ParticleOptions t, int n, double sp) { return rise(t, n, sp, 0); }
    private static KillEffects.Layer rise(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.RISE, n, sp, d); }
    private static KillEffects.Layer bolt(ParticleOptions t, int n, double sp) { return bolt(t, n, sp, 0); }
    private static KillEffects.Layer bolt(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.BOLT, n, sp, d); }
    private static KillEffects.Layer spiral(ParticleOptions t, int n, double sp) { return spiral(t, n, sp, 0); }
    private static KillEffects.Layer spiral(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.SPIRAL, n, sp, d); }
    private static KillEffects.Layer implode(ParticleOptions t, int n, double sp) { return implode(t, n, sp, 0); }
    private static KillEffects.Layer implode(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.IMPLODE, n, sp, d); }
    private static KillEffects.Layer fountain(ParticleOptions t, int n, double sp) { return fountain(t, n, sp, 0); }
    private static KillEffects.Layer fountain(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.FOUNTAIN, n, sp, d); }
    private static KillEffects.Layer column(ParticleOptions t, int n, double sp) { return column(t, n, sp, 0); }
    private static KillEffects.Layer column(ParticleOptions t, int n, double sp, int d) { return new KillEffects.Layer(t, KillEffects.COLUMN, n, sp, d); }
    private static KillEffects.Layer point(ParticleOptions t, int n, int d) { return new KillEffects.Layer(t, KillEffects.POINT, n, 0, d); }

    private static KillEffects.Snd sfx(Object ev, float vol, float pitch) { return sfx(ev, vol, pitch, 0); }
    private static KillEffects.Snd sfx(Object ev, float vol, float pitch, int d) { return new KillEffects.Snd(ev, vol, pitch, d); }

    private static KillEffects.Def def(String name, String blurb, int c1, int c2, Object... parts) {
        return new KillEffects.Def(name, blurb, c1, c2, false, parts);
    }

    static KillEffects.Def[] build() {
        return new KillEffects.Def[]{
                def("Meteor", "A flaming meteor slams down and explodes.", 0xFFEF4444, 0xFFFB923C,
                        bolt(LAVA, 20, 0.4), bolt(FLAME, 40, 0.5), point(EXPLOSION_EMITTER, 1, 4), burst(FLAME, 50, 0.5, 4),
                        ring(LARGE_SMOKE, 30, 0.4, 4), sfx(SoundEvents.FIRECHARGE_USE, 0.8f, 0.8f), sfx(SoundEvents.GENERIC_EXPLODE, 1.0f, 0.6f, 4)),
                def("Supernova", "Light collapses inward, then blows out.", 0xFFFDE68A, 0xFFF472B6,
                        implode(END_ROD, 50, 0.6), sfx(SoundEvents.BEACON_ACTIVATE, 0.7f, 1.6f),
                        burst(FIREWORK, 80, 0.7, 6), ring(END_ROD, 50, 0.6, 6), point(EXPLOSION_EMITTER, 1, 6),
                        sfx(SoundEvents.FIREWORK_ROCKET_BLAST, 1.0f, 0.7f, 6)),
                def("Black Hole", "Everything gets pulled into a dark void.", 0xFF7C3AED, 0xFF111827,
                        implode(PORTAL, 90, 0.7), implode(SMOKE, 40, 0.5), implode(REVERSE_PORTAL, 40, 0.5),
                        burst(SQUID_INK, 30, 0.3, 8), sfx(SoundEvents.ENDER_DRAGON_GROWL, 0.5f, 0.5f), sfx(SoundEvents.ENDERMAN_TELEPORT, 0.9f, 0.5f, 8)),
                def("Warden Roar", "Sculk shockwaves roll out with a roar.", 0xFF0F766E, 0xFF2DD4BF,
                        ring(SCULK_SOUL, 50, 0.3), ring(SCULK_SOUL, 50, 0.5, 4), ring(SCULK_SOUL, 50, 0.7, 8),
                        burst(SCULK_CHARGE_POP, 40, 0.4), sfx(SoundEvents.WARDEN_ROAR, 0.6f, 1.2f)),
                def("Sculk Pulse", "Three sonic booms pulse in a row.", 0xFF06B6D4, 0xFFA5F3FC,
                        point(SONIC_BOOM, 1, 0), ring(SCULK_SOUL, 40, 0.35), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.5f, 1.2f),
                        point(SONIC_BOOM, 1, 5), ring(SCULK_SOUL, 40, 0.45, 5), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.5f, 1.0f, 5),
                        point(SONIC_BOOM, 1, 10), ring(SCULK_SOUL, 40, 0.55, 10), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.6f, 0.8f, 10)),
                def("Void Rift", "A tear in space opens and snaps shut.", 0xFF6D28D9, 0xFF22D3EE,
                        ring(PORTAL, 60, 0.5), column(REVERSE_PORTAL, 40, 0.15), implode(PORTAL, 40, 0.5, 5),
                        sfx(SoundEvents.ENDERMAN_TELEPORT, 1.0f, 0.5f), sfx(SoundEvents.SHULKER_BULLET_HIT, 1.0f, 0.6f, 5)),
                def("Thunder God", "Lightning crashes down twice.", 0xFFFDE047, 0xFF93C5FD,
                        bolt(ELECTRIC_SPARK, 40, 0.3), bolt(END_ROD, 30, 0.2), burst(CRIT, 30, 0.5), burst(ELECTRIC_SPARK, 50, 0.7, 3),
                        bolt(ELECTRIC_SPARK, 30, 0.3, 5), sfx(SoundEvents.LIGHTNING_BOLT_THUNDER, 1.0f, 1.0f), sfx(SoundEvents.TRIDENT_THUNDER, 0.8f, 1.0f, 3)),
                def("Napalm", "A huge rolling fireball.", 0xFFF97316, 0xFFDC2626,
                        burst(FLAME, 100, 0.5), burst(LAVA, 30, 0.4), burst(LARGE_SMOKE, 30, 0.25), rise(FLAME, 30, 0.12),
                        point(EXPLOSION, 3, 0), sfx(SoundEvents.GENERIC_EXPLODE, 1.0f, 0.7f), sfx(SoundEvents.FIRECHARGE_USE, 1.0f, 0.6f, 2)),
                def("Sculk Bloom", "Sculk blooms out of the ground.", 0xFF0EA5E9, 0xFF22D3EE,
                        rise(SCULK_SOUL, 40, 0.08), burst(SCULK_CHARGE_POP, 30, 0.3), ring(SCULK_SOUL, 40, 0.3, 2),
                        sfx(SoundEvents.SCULK_SHRIEKER_SHRIEK, 0.6f, 1.2f)),
                def("Deep Dark", "The darkness closes in, then lets go.", 0xFF164E63, 0xFF22D3EE,
                        implode(SCULK_SOUL, 50, 0.6), implode(SQUID_INK, 30, 0.5), burst(SCULK_SOUL, 40, 0.4, 8), rise(SCULK_CHARGE_POP, 20, 0.1, 8),
                        sfx(SoundEvents.WARDEN_HEARTBEAT, 1.0f, 0.8f), sfx(SoundEvents.WARDEN_HEARTBEAT, 1.0f, 0.8f, 6)),
                def("Sculk Shrieker", "Shrieks ring out in sculk waves.", 0xFF0891B2, 0xFF67E8F9,
                        ring(SCULK_SOUL, 40, 0.25), ring(SCULK_SOUL, 40, 0.4, 3), ring(SCULK_SOUL, 40, 0.55, 6), ring(SCULK_SOUL, 40, 0.7, 9),
                        burst(SCULK_CHARGE_POP, 30, 0.3), sfx(SoundEvents.SCULK_SHRIEKER_SHRIEK, 1.0f, 1.0f), sfx(SoundEvents.SCULK_SHRIEKER_SHRIEK, 0.8f, 0.8f, 6)),
                def("Darkness Pulse", "Darkness gathers, then a boom lets go.", 0xFF0E7490, 0xFF1F2937,
                        implode(SQUID_INK, 50, 0.5), implode(SCULK_SOUL, 40, 0.6), sfx(SoundEvents.WARDEN_SONIC_CHARGE, 0.8f, 1.2f),
                        point(SONIC_BOOM, 1, 7), burst(SCULK_SOUL, 50, 0.5, 7), ring(SCULK_SOUL, 50, 0.6, 7), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.9f, 0.9f, 7)),
                def("Double Boom", "Two sonic booms back to back.", 0xFF22D3EE, 0xFFE0F2FE,
                        point(SONIC_BOOM, 1, 0), ring(SCULK_SOUL, 40, 0.35), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.8f, 1.1f),
                        point(SONIC_BOOM, 1, 4), ring(SCULK_SOUL, 50, 0.55, 4), burst(SCULK_CHARGE_POP, 30, 0.4, 4), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.9f, 0.9f, 4)),
                def("Sculk Catalyst", "Souls pour out of a sculk catalyst.", 0xFF06B6D4, 0xFF0F766E,
                        rise(SCULK_SOUL, 50, 0.12), fountain(SCULK_SOUL, 40, 0.5), burst(SCULK_CHARGE_POP, 30, 0.35),
                        sfx(SoundEvents.WARDEN_HEARTBEAT, 1.0f, 1.3f), sfx(SoundEvents.SCULK_SHRIEKER_SHRIEK, 0.5f, 1.5f, 2)),
                def("Ancient City", "Cold soul fire flickers up in the dark.", 0xFF38BDF8, 0xFF164E63,
                        rise(SOUL_FIRE_FLAME, 40, 0.12), rise(SCULK_SOUL, 30, 0.08), burst(SQUID_INK, 20, 0.2), ring(SOUL, 30, 0.3, 3),
                        sfx(SoundEvents.WARDEN_HEARTBEAT, 1.0f, 0.7f), sfx(SoundEvents.BELL_BLOCK, 0.5f, 0.5f, 4)),
        };
    }
}
