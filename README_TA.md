# BOSS AI – Hybrid Master Project

**Brand:** BOSS AI  
**Assistant mascot:** KETTVAN  
**Developer brand:** VINOTH KETTVAN  
**Stack:** Kotlin + Jetpack Compose  
**Languages planned:** Tamil, English, Tanglish

## இந்த ZIP-ல் என்ன உள்ளது?

- Android Studio திறக்கக்கூடிய ஆரம்ப Android project scaffold.
- Compose அடிப்படையிலான Chat / Studio / Tools / Settings UI.
- ராஜா அடையாளம் கொண்ட KETTVAN robot artwork.
- உங்கள் இரண்டு reference images.
- AntiGem Hybrid integration roadmap.
- Security, licensing, build மற்றும் Play Store checklist.

## முக்கியமான வரம்பு

இந்த ZIP ஒரு **starter project / UI prototype**. இது முழு AntiGem repository அல்ல. AI Chat-இல் தற்போது sample response மட்டுமே உள்ளது; microphone button மற்றும் Studio/Terminal பகுதிகள் UI placeholders. உண்மையான AI provider, Linux/Termux bridge, coding agents, GitHub operations, browser automation, APK build pipeline ஆகியவை இணைக்கப்பட வேண்டியுள்ளது.

## Build செய்வது

1. Android Studio-வில் இந்த project folder-ஐத் திறக்கவும்.
2. JDK 17 நிறுவப்பட்டிருக்க வேண்டும்.
3. Android SDK Platform 35 நிறுவவும்.
4. Gradle sync செய்யவும்.
5. `app` > `assembleDebug` இயக்கவும்.

CLI:
```bash
gradle :app:assembleDebug
```

APK உருவானால்:
`app/build/outputs/apk/debug/app-debug.apk`

இந்த ZIP-ஐ உருவாக்கும் சூழலில் Android SDK/Gradle build இயக்கப்படவில்லை; எனவே compile வெற்றி என்று உறுதி செய்யப்படவில்லை.

## Package identity

Starter app ID: `ai.bossai1` (10 characters).

AntiGem upstream-ஐ உண்மையாக fork/merge செய்யும்போது upstream build logic-ஐ மீண்டும் audit செய்ய வேண்டும். AntiGem source-ல் namespace `ai.antigem` ஆக உள்ளது. அதன் Terminal/companion/service assumptions-ஐ முழுமையாகப் புரியாமல் package ID அல்லது namespace மாற்ற வேண்டாம்.

## Next engineering steps

See `docs/IMPLEMENTATION_ROADMAP_TA.md`.
