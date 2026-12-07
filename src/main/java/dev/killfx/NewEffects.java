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
                def("Frost Nova", "A freezing ring blasts outward.", 0xFF93C5FD, 0xFFFFFFFF,
                        ring(SNOWFLAKE, 60, 0.45), ring(CLOUD, 40, 0.3), burst(SNOWFLAKE, 40, 0.4),
                        sfx(SoundEvents.GLASS_BREAK, 0.8f, 0.7f), sfx(SoundEvents.AMETHYST_BLOCK_CHIME, 0.8f, 1.4f)),
                def("Blizzard", "Snow dumps down on the spot.", 0xFFBAE6FD, 0xFFE0F2FE,
                        bolt(SNOWFLAKE, 90, 0.12), burst(CLOUD, 30, 0.15), rise(SNOWFLAKE, 30, 0.05),
                        sfx(SoundEvents.GLASS_BREAK, 0.6f, 0.5f)),
                def("Toxic Cloud", "A green poison cloud bursts out.", 0xFF84CC16, 0xFFA3E635,
                        burst(HAPPY_VILLAGER, 40, 0.3), burst(ITEM_SLIME, 30, 0.3), rise(HAPPY_VILLAGER, 25, 0.06),
                        sfx(SoundEvents.SLIME_SQUISH, 1.0f, 0.6f)),
                def("Plague", "Sickly spores drift off the body.", 0xFF65A30D, 0xFFEF4444,
                        rise(CRIMSON_SPORE, 40, 0.05), burst(WARPED_SPORE, 40, 0.25), burst(ITEM_SLIME, 20, 0.25),
                        sfx(SoundEvents.ELDER_GUARDIAN_CURSE, 0.4f, 1.4f)),
                def("Heartbreak", "Hearts shatter into angry sparks.", 0xFFFB7185, 0xFFDC2626,
                        burst(HEART, 25, 0.3), rise(HEART, 15, 0.08), burst(ANGRY_VILLAGER, 10, 0.3, 3),
                        sfx(SoundEvents.GLASS_BREAK, 0.7f, 0.8f)),
                def("Love Burst", "A shower of hearts and happy sparkles.", 0xFFF472B6, 0xFFFDA4AF,
                        burst(HEART, 40, 0.35), rise(HEART, 20, 0.1), rise(HAPPY_VILLAGER, 25, 0.08),
                        sfx(SoundEvents.PLAYER_LEVELUP, 0.7f, 1.6f)),
                def("Rage", "Fury explodes out in flames and smoke.", 0xFFDC2626, 0xFFF97316,
                        burst(ANGRY_VILLAGER, 30, 0.35), burst(FLAME, 30, 0.4), ring(SMOKE, 30, 0.35),
                        sfx(SoundEvents.ENDER_DRAGON_GROWL, 0.6f, 1.3f), sfx(SoundEvents.ANVIL_LAND, 0.6f, 0.7f)),
                def("Ghost", "A spooky spirit floats up and away.", 0xFFE2E8F0, 0xFF94A3B8,
                        rise(SOUL, 30, 0.07), rise(SCULK_SOUL, 20, 0.06), burst(POOF, 15, 0.1),
                        sfx(SoundEvents.GHAST_WARN, 0.5f, 1.6f)),
                def("Sculk Bloom", "Sculk blooms out of the ground.", 0xFF0EA5E9, 0xFF22D3EE,
                        rise(SCULK_SOUL, 40, 0.08), burst(SCULK_CHARGE_POP, 30, 0.3), ring(SCULK_SOUL, 40, 0.3, 2),
                        sfx(SoundEvents.SCULK_SHRIEKER_SHRIEK, 0.6f, 1.2f)),
                def("Warden Roar", "Sculk shockwaves roll out with a roar.", 0xFF0F766E, 0xFF2DD4BF,
                        ring(SCULK_SOUL, 50, 0.3), ring(SCULK_SOUL, 50, 0.5, 4), ring(SCULK_SOUL, 50, 0.7, 8),
                        burst(SCULK_CHARGE_POP, 40, 0.4), sfx(SoundEvents.WARDEN_ROAR, 0.6f, 1.2f)),
                def("Deep Dark", "The darkness closes in, then lets go.", 0xFF164E63, 0xFF22D3EE,
                        implode(SCULK_SOUL, 50, 0.6), implode(SQUID_INK, 30, 0.5), burst(SCULK_SOUL, 40, 0.4, 8), rise(SCULK_CHARGE_POP, 20, 0.1, 8),
                        sfx(SoundEvents.WARDEN_HEARTBEAT, 1.0f, 0.8f), sfx(SoundEvents.WARDEN_HEARTBEAT, 1.0f, 0.8f, 6)),
                def("Sculk Pulse", "Three sonic booms pulse in a row.", 0xFF06B6D4, 0xFFA5F3FC,
                        point(SONIC_BOOM, 1, 0), ring(SCULK_SOUL, 40, 0.35), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.5f, 1.2f),
                        point(SONIC_BOOM, 1, 5), ring(SCULK_SOUL, 40, 0.45, 5), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.5f, 1.0f, 5),
                        point(SONIC_BOOM, 1, 10), ring(SCULK_SOUL, 40, 0.55, 10), sfx(SoundEvents.WARDEN_SONIC_BOOM, 0.6f, 0.8f, 10)),
                def("Resonance", "Amethyst chimes ring out in waves.", 0xFFC084FC, 0xFFE9D5FF,
                        ring(END_ROD, 40, 0.3), ring(ENCHANTED_HIT, 40, 0.45, 3), ring(GLOW, 40, 0.6, 6),
                        sfx(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.0f), sfx(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.3f, 3), sfx(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0f, 1.7f, 6)),
                def("Crystal Shatter", "A crystal cracks into glowing shards.", 0xFFA78BFA, 0xFFF5F3FF,
                        burst(ENCHANTED_HIT, 60, 0.5), burst(END_ROD, 30, 0.35), ring(GLOW, 30, 0.4),
                        sfx(SoundEvents.AMETHYST_CLUSTER_BREAK, 1.0f, 1.0f), sfx(SoundEvents.GLASS_BREAK, 0.8f, 1.4f)),
                def("Magic Spell", "Runes spiral up in a spell circle.", 0xFF818CF8, 0xFFE879F9,
                        spiral(ENCHANT, 80, 0.5), burst(WITCH, 30, 0.3, 6), burst(ENCHANTED_HIT, 30, 0.4, 6),
                        sfx(SoundEvents.EVOKER_CAST_SPELL, 0.8f, 1.2f)),
                def("Witch Hex", "A purple hex pops with a cackle of smoke.", 0xFF9333EA, 0xFF4ADE80,
                        burst(WITCH, 60, 0.35), rise(WITCH, 25, 0.1), burst(SMOKE, 20, 0.2),
                        sfx(SoundEvents.EVOKER_CAST_SPELL, 0.8f, 0.7f)),
                def("Dragon Breath", "Purple dragon fire billows out.", 0xFFC026D3, 0xFFF0ABFC,
                        burst(DRAGON_BREATH, 70, 0.25), rise(DRAGON_BREATH, 40, 0.06), ring(DRAGON_BREATH, 30, 0.3, 3),
                        sfx(SoundEvents.ENDER_DRAGON_GROWL, 0.6f, 1.0f)),
                def("Void Rift", "A tear in space opens and snaps shut.", 0xFF6D28D9, 0xFF22D3EE,
                        ring(PORTAL, 60, 0.5), column(REVERSE_PORTAL, 40, 0.15), implode(PORTAL, 40, 0.5, 5),
                        sfx(SoundEvents.ENDERMAN_TELEPORT, 1.0f, 0.5f), sfx(SoundEvents.SHULKER_BULLET_HIT, 1.0f, 0.6f, 5)),
                def("Enchanter", "Glyphs swirl up from an enchanting table.", 0xFF60A5FA, 0xFFC4B5FD,
                        spiral(ENCHANT, 90, 0.4), burst(ENCHANTED_HIT, 30, 0.35, 8),
                        sfx(SoundEvents.ENCHANTMENT_TABLE_USE, 1.0f, 1.0f)),
                def("Ink Splat", "A big splash of black ink.", 0xFF1F2937, 0xFF6B7280,
                        burst(SQUID_INK, 70, 0.35), burst(SQUID_INK, 30, 0.15), ring(SQUID_INK, 20, 0.3),
                        sfx(SoundEvents.GENERIC_SPLASH, 1.0f, 0.8f)),
                def("Glow Ink", "A glowing splash that lights the area.", 0xFF2DD4BF, 0xFFA7F3D0,
                        burst(GLOW_SQUID_INK, 70, 0.35), rise(GLOW, 30, 0.08), burst(GLOW, 20, 0.2),
                        sfx(SoundEvents.GENERIC_SPLASH, 1.0f, 1.4f)),
                def("Tidal Wave", "A wave of water crashes outward.", 0xFF38BDF8, 0xFF0EA5E9,
                        ring(SPLASH, 80, 0.5), ring(BUBBLE, 30, 0.3, 2), burst(BUBBLE_POP, 30, 0.3), rise(BUBBLE, 25, 0.1),
                        sfx(SoundEvents.GENERIC_SPLASH, 1.0f, 0.7f)),
                def("Bubble Pop", "Hundreds of bubbles rise and pop.", 0xFF67E8F9, 0xFFBAE6FD,
                        rise(BUBBLE, 60, 0.12), burst(BUBBLE_POP, 40, 0.25, 5), sfx(SoundEvents.EXPERIENCE_ORB_PICKUP, 0.8f, 1.6f, 5)),
                def("Rain Dance", "A sudden downpour with distant thunder.", 0xFF60A5FA, 0xFFBFDBFE,
                        bolt(SPLASH, 80, 0.2), bolt(RAIN, 40, 0.3), burst(SPLASH, 20, 0.2, 4),
                        sfx(SoundEvents.LIGHTNING_BOLT_THUNDER, 0.4f, 0.8f), sfx(SoundEvents.GENERIC_SPLASH, 0.6f, 1.2f, 4)),
                def("Cherry Blossom", "Pink petals blow up and away.", 0xFFFBCFE8, 0xFFF472B6,
                        burst(CHERRY_LEAVES, 60, 0.25), rise(CHERRY_LEAVES, 40, 0.08), sfx(SoundEvents.NOTE_BLOCK_CHIME, 1.0f, 1.2f)),
                def("Petal Storm", "A spinning ring of petals.", 0xFFFDA4AF, 0xFFFFE4E6,
                        spiral(CHERRY_LEAVES, 90, 0.6), ring(CHERRY_LEAVES, 30, 0.3, 4), sfx(SoundEvents.NOTE_BLOCK_CHIME, 1.0f, 1.6f)),
                def("Spore Burst", "A mushroom puff of glowing spores.", 0xFF4ADE80, 0xFFA3E635,
                        burst(SPORE_BLOSSOM_AIR, 60, 0.25), rise(SPORE_BLOSSOM_AIR, 30, 0.06), burst(CRIMSON_SPORE, 20, 0.2),
                        sfx(SoundEvents.SLIME_SQUISH, 0.9f, 1.3f)),
                def("Confetti", "A party popper goes off.", 0xFFFACC15, 0xFFF472B6,
                        burst(HAPPY_VILLAGER, 40, 0.5), burst(FIREWORK, 40, 0.4), burst(NOTE, 20, 0.3),
                        sfx(SoundEvents.FIREWORK_ROCKET_TWINKLE, 1.0f, 1.0f), sfx(SoundEvents.FIREWORK_ROCKET_BLAST, 0.7f, 1.4f, 2)),
                def("Disco", "Music notes and glitter everywhere.", 0xFFE879F9, 0xFF22D3EE,
                        burst(NOTE, 40, 0.4), ring(NOTE, 30, 0.35), burst(GLOW, 30, 0.35),
                        sfx(SoundEvents.NOTE_BLOCK_PLING, 1.0f, 1.0f), sfx(SoundEvents.NOTE_BLOCK_BELL, 1.0f, 1.5f, 3)),
                def("Jackpot", "Gold bursts out like a slot machine win.", 0xFFFACC15, 0xFFFDE68A,
                        rise(TOTEM_OF_UNDYING, 50, 0.3), burst(GLOW, 40, 0.4), burst(TOTEM_OF_UNDYING, 30, 0.5),
                        sfx(SoundEvents.PLAYER_LEVELUP, 1.0f, 1.2f), sfx(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f, 3)),
                def("Gold Rush", "A fountain of golden sparks.", 0xFFF59E0B, 0xFFFCD34D,
                        fountain(TOTEM_OF_UNDYING, 60, 0.6), burst(GLOW, 30, 0.3),
                        sfx(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f), sfx(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.3f, 2),
                        sfx(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.6f, 4), sfx(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.9f, 6)),
                def("Level Up", "Green sparkles spiral up with a ding.", 0xFF4ADE80, 0xFFBBF7D0,
                        spiral(HAPPY_VILLAGER, 60, 0.5), spiral(END_ROD, 40, 0.5), rise(HAPPY_VILLAGER, 20, 0.12),
                        sfx(SoundEvents.PLAYER_LEVELUP, 1.0f, 1.0f)),
                def("Holy Light", "Light pours down from above.", 0xFFFEF3C7, 0xFFFDE047,
                        bolt(END_ROD, 50, 0.08), rise(GLOW, 30, 0.1), ring(END_ROD, 40, 0.25, 4),
                        sfx(SoundEvents.BEACON_ACTIVATE, 0.8f, 1.4f), sfx(SoundEvents.BELL_BLOCK, 0.8f, 1.2f, 4)),
                def("Angel Wings", "Soft white feathers float up.", 0xFFF8FAFC, 0xFFBAE6FD,
                        fountain(CLOUD, 40, 0.3), burst(END_ROD, 40, 0.3), rise(END_ROD, 20, 0.1),
                        sfx(SoundEvents.ALLAY_ITEM_GIVEN, 1.0f, 1.2f), sfx(SoundEvents.BELL_BLOCK, 0.7f, 1.6f, 3)),
                def("Beacon", "A tall beam of light shoots up.", 0xFF67E8F9, 0xFFFFFFFF,
                        column(END_ROD, 80, 0.6), ring(GLOW, 40, 0.35), burst(END_ROD, 15, 0.2),
                        sfx(SoundEvents.BEACON_ACTIVATE, 1.0f, 1.0f)),
                def("Thunder God", "Lightning crashes down twice.", 0xFFFDE047, 0xFF93C5FD,
                        bolt(ELECTRIC_SPARK, 40, 0.3), bolt(END_ROD, 30, 0.2), burst(CRIT, 30, 0.5), burst(ELECTRIC_SPARK, 50, 0.7, 3),
                        bolt(ELECTRIC_SPARK, 30, 0.3, 5), sfx(SoundEvents.LIGHTNING_BOLT_THUNDER, 1.0f, 1.0f), sfx(SoundEvents.TRIDENT_THUNDER, 0.8f, 1.0f, 3)),
                def("Static Shock", "A sharp crackle of static.", 0xFFFEF08A, 0xFF7DD3FC,
                        burst(ELECTRIC_SPARK, 80, 0.6), ring(ELECTRIC_SPARK, 40, 0.5), sfx(SoundEvents.LIGHTNING_BOLT_IMPACT, 0.6f, 1.8f)),
                def("Tesla Coil", "Electric arcs coil upward then discharge.", 0xFF38BDF8, 0xFFFDE047,
                        spiral(ELECTRIC_SPARK, 90, 0.7), burst(ELECTRIC_SPARK, 60, 0.7, 6), burst(CRIT, 20, 0.5, 6),
                        sfx(SoundEvents.TRIDENT_THUNDER, 0.7f, 1.4f, 6)),
                def("Plasma", "A burst of hot blue plasma.", 0xFF22D3EE, 0xFF818CF8,
                        burst(SOUL_FIRE_FLAME, 60, 0.45), burst(ELECTRIC_SPARK, 40, 0.5), burst(GLOW, 20, 0.3),
                        sfx(SoundEvents.BLAZE_SHOOT, 1.0f, 1.4f)),
                def("Soul Fire Blast", "A blue-flame explosion.", 0xFF2DD4BF, 0xFF38BDF8,
                        burst(SOUL_FIRE_FLAME, 80, 0.5), burst(SOUL, 25, 0.2), ring(SMOKE, 30, 0.35),
                        sfx(SoundEvents.GENERIC_EXPLODE, 0.8f, 1.2f), sfx(SoundEvents.FIRECHARGE_USE, 0.8f, 0.7f)),
                def("Napalm", "A huge rolling fireball.", 0xFFF97316, 0xFFDC2626,
                        burst(FLAME, 100, 0.5), burst(LAVA, 30, 0.4), burst(LARGE_SMOKE, 30, 0.25), rise(FLAME, 30, 0.12),
                        point(EXPLOSION, 3, 0), sfx(SoundEvents.GENERIC_EXPLODE, 1.0f, 0.7f), sfx(SoundEvents.FIRECHARGE_USE, 1.0f, 0.6f, 2)),
                def("Volcano", "Lava erupts straight up.", 0xFFEF4444, 0xFFFBBF24,
                        fountain(LAVA, 60, 0.7), fountain(FLAME, 60, 0.6), rise(LARGE_SMOKE, 30, 0.2),
                        sfx(SoundEvents.GENERIC_EXPLODE, 0.9f, 0.5)),
                def("Ash Fall", "Burnt ash drifts down and away.", 0xFF9CA3AF, 0xFFE5E7EB,
                        burst(ASH, 60, 0.2), burst(WHITE_ASH, 60, 0.2), rise(SMOKE, 20, 0.08),
                        sfx(SoundEvents.FIRE_EXTINGUISH, 0.8f, 0.8f)),
                def("Ember Swirl", "A tornado of glowing embers.", 0xFFFB923C, 0xFFFDE047,
                        spiral(FLAME, 70, 0.7), spiral(SMALL_FLAME, 50, 0.5), rise(LAVA, 15, 0.15),
                        sfx(SoundEvents.FIRECHARGE_USE, 1.0f, 1.1f)),
                def("Smoke Bomb", "A thick cloud of smoke hides the spot.", 0xFF6B7280, 0xFFD1D5DB,
                        burst(LARGE_SMOKE, 60, 0.2), burst(SMOKE, 60, 0.25), burst(CAMPFIRE_COSY_SMOKE, 25, 0.1), burst(POOF, 20, 0.2),
                        sfx(SoundEvents.FIRE_EXTINGUISH, 1.0f, 0.6f)),
                def("Ninja Vanish", "They poof away in a quick slash.", 0xFF4B5563, 0xFFE5E7EB,
                        burst(POOF, 40, 0.3), burst(SMOKE, 30, 0.2), point(SWEEP_ATTACK, 2, 0),
                        sfx(SoundEvents.PLAYER_ATTACK_SWEEP, 1.0f, 1.2f), sfx(SoundEvents.ENDERMAN_TELEPORT, 0.6f, 1.6f, 2)),
                def("Critical Slash", "A big critical hit with a flash of slashes.", 0xFFFDE047, 0xFFEF4444,
                        burst(CRIT, 60, 0.6), point(DAMAGE_INDICATOR, 10, 0), point(SWEEP_ATTACK, 3, 0), ring(CRIT, 30, 0.5),
                        sfx(SoundEvents.PLAYER_ATTACK_CRIT, 1.0f, 1.0f)),
        };
    }
}
