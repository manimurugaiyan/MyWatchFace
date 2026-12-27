# Analog Info Board (Wear OS + Phone Companion)

Custom Watch Face Format (WFF v2) project featuring:
- **Live (Active) View:** Daily Dashboard layout with 8 customizable complication slots (3 top circular gauges/shortcuts, 4 outer curved edge slots, and 1 bottom multi-line weather/info box) plus large digital clock and date.
- **AOD (Ambient) View:** Sleek lume-style hollow analog clock hands on a pure black (`#000000`) background with subtle periodic 1-minute orbital pixel shift (`±3px`) for OLED burn-in protection.
- **Mobile Companion App (`:mobile`):** Includes an **Apply Watch Face on Watch** button that opens the watch face selection/activation prompt directly on your paired Galaxy Watch via `RemoteActivityHelper`.

## Folder Structure
- `.github/workflows/build.yml` — Automated GitHub Actions workflow to build both `:wear` and `:mobile` APKs.
- `wear/` — Pure XML Watch Face Format (`watchface.xml`) module (`android:hasCode="false"`).
- `mobile/` — Kotlin Android phone companion app with one-tap watch activation.

## Building Locally or via GitHub Actions
1. Push this repository to GitHub (GitHub Actions will automatically build `wear-debug.apk` and `mobile-debug.apk`).
2. Or build locally with Gradle:
   ```bash
   ./gradlew :wear:assembleDebug :mobile:assembleDebug
   ```
3. Install `wear-debug.apk` onto your Galaxy Watch 9 via Wireless ADB (`adb install -r wear-debug.apk`), then open Galaxy Wearable or the companion phone app to apply and customize the 8 complications.
