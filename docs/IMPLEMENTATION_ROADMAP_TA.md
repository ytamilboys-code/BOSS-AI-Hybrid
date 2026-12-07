# BOSS AI Hybrid Implementation Roadmap

## Stage 0 – Safe foundation
- Keep upstream AntiGem as an untouched upstream remote.
- Create a separate BOSS AI fork/repository.
- Tag the imported upstream baseline.
- Create feature branches; never work directly on upstream main.
- Preserve original notices and license files.

## Stage 1 – Repository audit
Audit:
- `app/build.gradle.kts`, `settings.gradle.kts`, Gradle version catalog.
- `app/src/main/AndroidManifest.xml`.
- Kotlin source packages and navigation.
- `agy_ide_bridge/` Go service and build scripts.
- `termux-am` submodule and Termux bootstrap/runtime assets.
- Native ABI assets, glibc, proot and terminal launch path.
- Release workflows, signing, update mechanism, network downloads.
- Permissions, accessibility service, local ports and exported components.

Deliver an inventory: path, purpose, dependency, risk, keep/change/remove recommendation.

## Stage 2 – Branding
- App label: BOSS AI.
- Mascot: KETTVAN royal floating orb.
- Colors: deep charcoal, royal red, gold, electric blue.
- Create adaptive launcher icon, monochrome icon, splash art, chat avatar.
- Use generated original artwork and user-provided images as references.
- Do not reuse third-party watermarked art.

## Stage 3 – UI integration
- Replace only presentation layer after mapping upstream navigation.
- Main screen: minimal chat.
- Internal screens: Studio, Agents, Terminal, Browser, GitHub, Settings.
- Tamil / English / Tanglish resource files.
- Accessibility labels and scalable typography.

## Stage 4 – AI integration
- Preserve existing upstream agent adapters.
- Add provider settings and secure credential storage.
- Never hardcode API keys.
- Streaming responses, cancellation, conversation history.
- Speech recognition and Android TextToSpeech.
- Clearly show tool execution and request permissions before sensitive actions.

## Stage 5 – Developer tools
- Retain upstream Terminal/Go bridge and Termux dependencies.
- Validate local port allocation and package identity.
- Test on real ARM64 Android device.
- Verify file access, process lifecycle, background restrictions.
- Git operations require explicit repository selection and safe credential handling.

## Stage 6 – Release hardening
- Remove hardcoded signing passwords from build files.
- Use local untracked properties or CI secrets.
- Generate SBOM and third-party notices.
- GPL-3.0 compliance review and corresponding source distribution.
- Test debug and release variants, upgrade path, backup/restore.
- Verify target SDK and Play policy requirements at release time.

## Acceptance criteria
- Clean build on a documented environment.
- Install, launch, upgrade and uninstall tests.
- Chat provider request/response test.
- Voice permission and speech test.
- Terminal start/stop and command test.
- Agent adapter smoke tests.
- Git clone/status/commit/push tests in a test repository.
- No secrets in source or logs.
- License and privacy disclosures included.
