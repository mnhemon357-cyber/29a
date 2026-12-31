# 29A Cyber Guardian — Enterprise Security Community

**Tagline:** An open source cyber security protection community and cyber guardian of your digital identity  
**Motto:** Beyond future  
**Foundation:** EMON INDUSTRY  
**Manufacturer / project:** EMON INDUSTRY / 29A  
**Powered by:** EMON INDUSTRY / 29A

## Organisation profile

- **Name:** MD EMON RAHMAN PRODHAN
- **Position:** Managing Director, EMON INDUSTRY
- **Motto:** “Beyond future”
- **Vision statement supplied:** “Clear vision is important and I think, everybody has a complete view of completence.”

This profile is supplied by the project owner. It is not independent verification of corporate registration, certification, manufacturing authority, or legal status.

## Project scope

29A Cyber Guardian is intended as an open-source, defensive security community and Android security dashboard. Planned areas include:

1. Device and app security inventory.
2. Malware and potentially unwanted application indicators.
3. Ransomware warning signals and backup-integrity checks.
4. Spyware-risk indicators, permissions, accessibility and device-admin review.
5. Network status, DNS configuration review and authorised network metadata.
6. Bluetooth adapter and user-authorised nearby-device status.
7. Android sensor inventory and user-visible privacy controls.
8. Client/server and peer-to-peer security monitoring on authorised systems.
9. Email sender/domain/header phishing checks when a supported mail integration is configured.
10. Evidence notes, SHA-256 integrity records and printable reports.
11. Enterprise dashboard, visible notifications and user-controlled background behaviour.

## Important technical boundaries

- **RAT / remote access trojan:** defensive indicators only; no remote-control payload.
- **Ransomware:** detection and recovery guidance only; no ransomware code.
- **Rootkit / root access:** read-only integrity and privilege indicators; no kernel injection or privilege escalation.
- **systemd / systemctl / service:** read-only service inspection on systems where the operator has permission. Android does not generally expose Linux systemd services to ordinary apps.
- **Enterprise client/server and P2P:** authorised endpoint inventory and connection metadata only.
- **Hidden topology:** no covert topology discovery or interception. Network maps require authorised telemetry.
- **802.11p:** vehicular DSRC technology, not a stealth protocol. Compatible radio hardware and drivers are required; ordinary phone Wi-Fi support must not be assumed.
- **IP examples:** `127.0.0.1` is loopback. `1.0.0.2` and `0.255.255.255` are not evidence of a Cloudflare-controlled randomised subnet. Firewall integration requires explicit configuration.
- **Wi-Fi:** Android exposes limited active-network information to ordinary applications. No unrestricted capture of other users' traffic.
- **Bluetooth:** adapter state and permitted nearby-device information only; runtime permission is required on modern Android.
- **Sensors:** list sensors exposed by Android. Sensor blocking requires OS/vendor support and user consent.
- **ADB / scrcpy:** user-authorised debugging and screen mirroring only.
- **Android / Andronix / WSL:** separate environments; no assumption that host and subsystem share the same kernel or network visibility.
- **SD card / Btrfs:** storage access is scoped by Android permissions. Btrfs support is not assumed.
- **TLS / SSL / SSH:** inspect configuration and certificate metadata. Encryption does not grant access to plaintext.
- **Kernel injection / compromised service:** documented as threat categories only; no injection or service-compromise capability.
- **Windows registry:** read-only review on authorised Windows systems. Android does not use the Windows registry.
- **Keyloggers:** detect risk indicators; do not capture keystrokes.

## Evidence and legal status

See `LEGAL_NOTICE_AND_EVIDENCE_README.md` for the complete user-supplied proclamation, evidence transcription, consent requirements, and chain-of-custody checklist.

All third-party names, domain associations, key fingerprints, APNIC/WHOIS references, compromise allegations, and purported public-key data supplied by the user are **unverified**. They are not findings of wrongdoing or proof of ownership. Do not publish accusations as facts.

The supplied SHA-256 string is recorded as user-provided data only. A hash is an integrity digest, not proof of identity, ownership, malware, compromise, or a valid signature. Independently hash the original evidence file and document acquisition metadata before relying on it.

## Current application implementation

The included Android source currently contains:
- Compose-based dashboard;
- developer profile image supplied for this project;
- active network transport/validation display;
- Bluetooth adapter state with permission-aware handling;
- Android sensor inventory;
- 802.11p capability disclaimer;
- user-triggered visible notification;
- boot-time visible reminder.

Not yet implemented or independently validated:
- full antivirus engine;
- reliable ransomware detection;
- complete spyware or bloatware detection;
- unrestricted packet capture or full LAN topology;
- 802.11p radio support;
- enterprise server, SIEM, email or cloud threat-intelligence integration;
- background sensor blocking or kernel security enforcement.

This archive is **source code and documentation**, not a compiled, tested, certified or production-ready security product. Build and test on the target device before deployment.

## GitHub security

Never store a GitHub personal access token in source code, APKs, ZIP files, shell scripts, Git history, screenshots, or chat. Authenticate using GitHub CLI (`gh auth login`) and revoke any token previously exposed. Review staged changes before pushing.

**Powered by EMON INDUSTRY / 29A — Beyond future.**
