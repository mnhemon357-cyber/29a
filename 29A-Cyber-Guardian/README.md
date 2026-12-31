# 29A Cyber Guardian 3.0 — Android Studio source

A defensive Android security workspace reconstructed as a clean source project from the supplied APK's observable identity and embedded assets.

## APK-derived observations
- Package: `bd.emonindustry.cyberguardian29a`
- Main activity class: `bd.emonindustry.cyberguardian29a.MainActivity`
- Kotlin / Android Gradle Plugin 8.5.2 indicators
- Embedded asset: `assets/cyber_guardian_root_ca.der`
- Existing DEX strings indicate bundled-CA checks, proxy inspection, and an anti-spyware scan workflow.

## Implemented in this starter
- Dark SOC-style dashboard
- Local X.509 certificate metadata and DER SHA-256 inspection
- Passive Android connectivity and Java proxy-property inspection
- Basic device/build information and limited root-path indicators
- Explicit scope and evidence caveats

## Build
1. Open this folder in Android Studio.
2. Use JDK 17 and Android SDK Platform 35.
3. Allow Gradle to sync dependencies.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).

## Security boundaries / not yet implemented
This is not a drop-in upgrade of the original APK and has not been built or device-tested here. It does not claim live malware detection, packet capture, firewall enforcement, root detection certainty, system trust-store enumeration, or network topology discovery. Those require separate Android APIs, permissions, platform support, and validation.

## Next engineering phases
1. Add permission/app inventory using Android package visibility rules and user consent.
2. Add signed, timestamped evidence export (JSON/CSV/PDF) and integrity verification.
3. Add certificate-chain and TLS endpoint diagnostics for explicitly supplied hosts.
4. Add passive local network inventory and opt-in authorised active discovery.
5. Add IOC enrichment through user-configured threat-intelligence providers.
6. Add incident timeline, severity model, and false-positive handling.
7. Add tests, dependency review, release signing, and reproducible build workflow.

All active tests must be limited to systems and networks owned by the operator or covered by written authorisation.

## Professional frameworks and lab learning workspace (v3.1)
The Academy navigation now includes educational tracks for:
- Offensive Security methodology and authorised lab tracking
- Darktrace-inspired behavioural detection concepts (not a Darktrace product integration)
- CISSP eight-domain knowledge map
- CISA audit and assurance knowledge map
- CompTIA Security+, Network+ and Linux+ study tracks
- Red Hat Enterprise Linux administration lab topics
- Linux Foundation learning topics

These are learning/reference modules. They do not imply endorsement, certification, official course content, or integration with OffSec, Darktrace, ISC2, ISACA, CompTIA, Red Hat, or the Linux Foundation. Use trademarks only to identify relevant learning topics.
