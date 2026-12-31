# 29A Cyber Guardian — Identity, Proclamation & Evidence Readme

**Document status:** User-supplied project statement and preliminary evidence index  
**Version:** 3.1.1  
**Foundation:** EMON INDUSTRY  
**Manufacturer / project:** EMON INDUSTRY / 29A  
**Powered by:** EMON INDUSTRY / 29A

## 1. Organisation identity

**29A**  
“An open source cyber security protection community and cyber guardian of your digital identity”

- **Name:** MD EMON RAHMAN PRODHAN
- **Position:** Managing Director, EMON INDUSTRY
- **Motto:** “Beyond future”
- **Foundation:** EMON INDUSTRY
- **Manufacturer:** EMON INDUSTRY / 29A
- **Powered by:** EMON INDUSTRY / 29A

**Vision statement supplied by the organisation:**  
“Clear vision is important and I think, everybody has a complete view of completence.”

This is an organisation-provided identity statement. It is not independent verification of corporate registration, manufacturing status, certification, or legal authority.

## 2. Security proclamation — defensive interpretation

The following labels were supplied for the project. They are treated as **threat categories / inspection topics**, not findings that a device, person, domain, server, or network is compromised.

| Supplied label | Safe defensive scope |
|---|---|
| RAT — Remote Access Trojan | Detect suspicious remote-control behaviours, persistence indicators and unexpected permissions on owned devices. |
| Ransomware | Detect suspicious bulk file changes, known indicators and backup-integrity issues. Ransomware is not necessarily server-based. |
| ROOTKILL / rootkit | Audit privileged persistence and root indicators. No kernel modification or privilege escalation is performed. |
| SYSTMD / SYSTEMCTL / SERVICE | Read-only review of service status and startup configuration on systems where the operator has permission. |
| Enterprise client/domain/server and peer-to-peer | Document authorised client-server and peer-to-peer relationships; identify unexpected endpoints from permitted telemetry. |
| Hidden topology / 2P | Explain and map authorised peer-to-peer connections. No covert discovery or hidden interception. |
| 802.11p | Dedicated vehicular / DSRC communications technology. Support requires compatible radio hardware and drivers; it is not a stealth protocol. |
| IP and subnet examples | Treat 1.0.0.2, 127.0.0.1 and 0.255.255.255 as user-supplied examples only. They do not establish a Cloudflare-controlled randomised subnet. 127.0.0.1 is loopback. |
| Cloudflare firewall | Optional, explicitly configured perimeter service; no Cloudflare integration is implied by this document. |
| Device sensor block / spyware | Show available sensors and review app permissions. Blocking sensors requires platform support and user consent. |
| Criminal investigation / PBI | Preserve evidence and consent records. Do not imply Police Bureau of Investigation affiliation or investigative authority. |
| Keyloggers / Android / Andronix / nearby hosts | Audit suspicious input-capture permissions, accessibility services and authorised nearby connections. No keystroke capture. |
| SD-card / Unix / Btrfs | Inventory accessible filesystems and storage metadata. Android app access is permission-limited; Btrfs is not assumed. |
| scrcpy / ADB / mini-screen | User-authorised debugging and screen mirroring only. No silent screen capture. |
| WSL / wireless | Document Windows Subsystem for Linux and wireless lab setup as separate environments. |
| SSL / SSH / secure sockets | Inspect TLS/SSH configuration and certificate metadata. Encryption does not grant access to encrypted content. |
| Kernel injection / custom service | Treat as a high-risk threat indicator for defensive investigation only. No injection or service compromise code is included. |
| Registry / administration | Windows registry review is read-only and authorised. Android does not use the Windows registry. |

## 3. Privilege and compromise assertions

The phrases `{root privileged}` and `"kernel compromised"` are **unverified statements**, not established facts. The application must never show a compromised verdict unless supported by reproducible evidence and a documented validation method.

A fingerprint or hash is an integrity identifier, not proof of identity, ownership, malware, compromise, or a valid digital signature.

## 4. Cryptographic evidence supplied

**Algorithm stated:** SHA-256  
**User-supplied digest:**
```text
7f83b1657ff1fc53b92dc18148a1d65dfc2d4b1fa9d8ef25d29f86447b1c3d9a
```

The digest is recorded exactly as supplied. No source file, acquisition method, timestamp, signing key, certificate chain, or independent verification was provided with the statement. Therefore this is **not yet a verified file hash or cryptographic signature**.

To establish integrity, hash the original acquired file and record:
- original filename and byte size;
- acquisition date/time and timezone;
- source device and acquisition method;
- SHA-256 output from a trusted tool;
- examiner and witness;
- custody transfers and storage location.

## 5. DNS notes supplied

The following resolver addresses were supplied as examples:
- 1.1.1.1
- 8.8.8.8
- 9.9.9.9
- 4.4.4.4
- 8.8.4.4

The input text contains a malformed `8.8.8.` entry. Confirm resolver addresses before configuring them. DNS configuration does not prove that a device certificate is false or that traffic is being intercepted.

The supplied shell fragments are incomplete and contain invalid or unsafe commands/paths. They are retained as source notes only; do not execute them as a script. In particular, `sudo`, `systemctl`, `chmod +X`, `~/etc/apt/sources.list`, the ISO URL, and `kill pid | [id no]` are not a validated installation procedure.

## 6. Third-party identity, WHOIS, APNIC and PGP material

The supplied text names a third party and includes a domain, alleged key fingerprints, APNIC keyring strings, and a purported PGP public-key block. These items are **unverified user-provided material**. This project does not assert that the named person controls the domain, owns the keys, is responsible for an incident, or has compromised any system.

The displayed key material is not sufficient to establish a valid OpenPGP identity or APNIC registry record. A fingerprint must be calculated from the complete, authentic public key and compared against an independently trusted publication. Domain ownership and routing information require separate authoritative checks.

**Privacy / legal caution:** Do not publish personal allegations, third-party identifiers, key fragments, or attribution claims as confirmed findings. Preserve originals privately and redact public reports unless disclosure is lawful and necessary.

## 7. PEN100 evidence index

User-supplied labels:
- Certificate filename: `EMON_INDUSTRY_29A_cyber_guardian_project_721r.cert`
- Manufacturer label: `EMON INDUSTRY.PVT.LTD`
- Additional filename: `Chiken.cert`
- Claimed keyring version: `APNIC Keyring v5.4.1`
- Claimed subject: `Kazi Mahbubul (IRT-DAFFODILNET-BD)`
- Claimed domain references: `daffodilnet.com` and `bgp.he.net`
- Claimed signature format: PGP public-key block
- Claimed fingerprint strings: `0-2X1Z-9W25-QY5M-K8L0` and `4B3V-2X1Z-9W25-QY5M-K8L0`

These are transcribed as submitted, not validated. The two fingerprint strings differ. No certificate or complete key file was supplied here for cryptographic validation. The filename extension `.cert` alone does not establish certificate format or trust.

## 8. Legal cyber-crime consent and authorisation

This project is a defensive security and evidence-management tool. Before any active assessment, obtain written permission from the device owner and network/system owner. Consent should identify:
- consenting organisation and authorised representative;
- device, domain, IP range and systems in scope;
- permitted methods and prohibited actions;
- start/end time and emergency contact;
- data types that may be collected;
- retention, access, disclosure and deletion terms;
- signatures and date.

A consent statement does not grant authority over third-party infrastructure and does not replace legal process or statutory permissions. This template is not legal advice and does not establish PBI, police, court, or government affiliation.

## 9. Evidence handling checklist

- [ ] Record scope and written authorisation.
- [ ] Preserve original files; work from verified copies.
- [ ] Calculate SHA-256 from each original and working copy.
- [ ] Record UTC/local timezone and tool versions.
- [ ] Keep unmodified raw logs separate from analyst notes.
- [ ] Record every transfer and access event.
- [ ] Distinguish observed facts, user allegations, hypotheses and conclusions.
- [ ] Redact secrets, private keys, tokens, personal data and unrelated third-party identifiers.
- [ ] Have a second reviewer validate material conclusions.

## 10. Application capability disclaimer

The Android application currently displays selected local device, network, Bluetooth and sensor status. It does not provide a full antivirus engine, unrestricted packet capture, covert surveillance, kernel injection, rootkit removal, complete LAN topology discovery, or verified 802.11p support. Android permissions and hardware determine what can be observed. Unsupported features must be labelled unavailable, not silently simulated.

**Powered by EMON INDUSTRY / 29A — Beyond future.**
