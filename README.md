# Kill FX (Fabric, Minecraft 1.21.11)

When you kill a player or mob, they blow up (or burst into fireworks, lightning, souls and more).

- 59 effects + Random: the original 9 (Blast, Fireworks, Soul Release, Lightning, Totem Pop, Ender Vanish, Shatter, Inferno, Sonic Boom) plus 50 new ones (Meteor, Supernova, Black Hole, Warden Roar, Sculk Pulse, Thunder God, Napalm, Cherry Blossom...). The Effects tab scrolls with the mouse wheel.
- Sonic Boom is warden style: sculk charge-up, boom beams, sculk shockwave (and is the default effect)
- Kill popup with streaks (Double Kill, Triple Kill...) and an optional screen flash
- Make your own effects in the Custom tab (up to 8): two particle types, shape, amount, speed, sound
- Panel styled like Sixbell Studios: glowing border, animated theme backdrop, 73 themes (new animated backdrops: Ripple and Scanline)
- Press **J** (rebindable under Controls > Miscellaneous) to open the panel. Client-side only, works on any server.

How a kill counts: you hit something, and it dies within the "credit window" (default 5s). Melee hits are tracked (arrows and other ranged kills are not).

## Build
Push this folder to GitHub: the `build` workflow runs and uploads `kill-fx.jar` as an artifact.
Or locally with Java 21 and Gradle 9: `gradle build` -> `build/libs/kill-fx.jar`.
Needs Fabric Loader 0.18+ and Fabric API for 1.21.11.

Settings are saved in `config/killfx.json`.
