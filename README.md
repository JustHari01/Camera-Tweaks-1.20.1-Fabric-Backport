# Camera Tweaks for Fabric 1.20.1

Unofficial backport of [Camera Tweaks 1.7.1 by ItsFelix5](https://github.com/ItsFelix5/CameraTweaks/tree/0937000c89026fc1f2d7519e80f57da706a733b8). Released under MIT. See NOTICE.

## Playing

Install on the client with Java 17+, Fabric Loader 0.16.14+, Fabric API and YetAnotherConfigLib 3.6.6 for Fabric 1.20.1. Mod Menu 7.2.2 is optional for settings. Check server rules before using freecam or fullbright.

Hold C to zoom, press G to switch freecam and Y for fullbright. Configure freelook bindings in Controls. Third-person presets support camera offset, rotation, collision and field of view. The backport uses vanilla 1.20.1 camera scale.

## Building

Use Gradle 8.14.3 and JDK 21 targeting Java 17. Save the Fabric jar from [YACL 3.6.6](https://modrinth.com/mod/yacl/version/dvS5DjUA) to deps/yacl.jar. SHA-256 is 7A2389CA436EA8F7ABEE787D6373F9526DEECE5D06785F3623B7FE89BD9B31AC.

Run gradle clean build. Only distribute the remapped jar in build/libs.

## Headless client checks

In a disposable checkout, extract META-INF/jars/gson-0.2.1.jar and META-INF/jars/json-0.2.1.jar from YACL into deps/ preserving their paths. Run gradle -b check.gradle clean runClient. This writes test settings inside run/config. Check for both PASS messages. Rebuild with the default script afterward.

The probe transforms target classes, tests zoom interpolation and reloads configuration. It exits before the window opens. Visual rendering, input and multiplayer behavior require in-game testing.
