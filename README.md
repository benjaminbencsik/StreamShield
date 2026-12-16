# StreamShield 0.2
Experimental Android / Android TV DNS monitor and manual domain filter for Netflix, Hulu and Peacock. No verified advertising signatures. Monitoring only is enabled by default. Logs are in-memory; DNS requests go unencrypted to Cloudflare 1.1.1.1. Only IPv4 UDP DNS to the virtual resolver is intercepted; encrypted DNS, TCP DNS and other traffic are not filtered. No DRM or TLS modification. Select one service at a time to attribute requests. Stop and restart after changing selections. Remove rules if playback breaks.

Build: JDK 17, Android SDK 35, Gradle 8.9. Run `gradle :app:assembleDebug` or download the APK from GitHub Actions artifacts when available. Device testing and ad removal remain unverified.
