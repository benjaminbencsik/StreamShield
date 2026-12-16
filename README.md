# StreamShield

Experimental DNS filtering app for Android phones and Android TV (including Onn 4K).

## Download

**[Download StreamShield from Releases](https://github.com/benjaminbencsik/StreamShield/releases)**

Download the `.apk` under Assets when the release is published. Alternatively, signed-in GitHub users can open [the successful build](https://github.com/benjaminbencsik/StreamShield/actions/runs/49841326663) and download the ZIP under Artifacts.

## Install and use

1. Install the downloaded APK (extract it first if using the Actions ZIP). Allow installation from your chosen source if Android prompts you.
2. Open StreamShield and select Netflix, Hulu or Peacock.
3. Leave **Monitoring only** enabled initially.
4. Select **Start streaming filter** and approve the Android VPN prompt.
5. Open your streaming app and watch the DNS traffic log. Use Mark ad started / ended when possible, then Share diagnostic log to export the text. Counters count DNS requests, not video ads.
6. To test blocking, enter domains (one per line), disable monitoring only, and save. Stop and restart the filter after changing service selections. Remove rules or stop the filter if playback breaks.

## What works

- Netflix, Hulu and Peacock app selection
- Local VPN, timestamped DNS monitoring, duplicate grouping and manual domain blocking
- Separate editable service rules (select only one installed service to apply its profile)
- In-memory counters, ad markers and shareable log; sharing is optional
- Android 8.0+ and Android TV launcher support
- No root required

## Limitations

This is a test build, not a proven video ad blocker. No verified ad blocklists are included; profiles start empty. Uninstall an earlier debug build if Android reports a signing conflict (this deletes app settings). Server-side ads and encrypted DNS may bypass filtering. Only IPv4 UDP DNS to the virtual resolver is intercepted. DNS requests are sent unencrypted to Cloudflare (1.1.1.1); traffic logs are stored in memory. Device compatibility and ad removal have not been verified.

## Build from source

Use JDK 17, Android SDK 35 and Gradle 8.9:

```sh
gradle :app:assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`. GitHub Actions also builds APKs on pushes to `main`.
