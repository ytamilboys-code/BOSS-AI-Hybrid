# AntiGem upstream – License & Security Notes

The upstream `antigem/antigem` repository identifies its license as GNU GPL v3.0. Before distributing a derivative:
- Retain copyright and license notices.
- Mark modified files and modification dates where appropriate.
- Provide the corresponding source for the GPL-covered derivative work under GPL-3.0 terms.
- Include required license texts and third-party notices.
- Review bundled binaries, submodules, fonts, icons and external components separately.
- Do not describe the derivative as closed-source/proprietary unless a separate license grant permits it.

Security audit finding from the inspected upstream Gradle file:
- A release signing configuration contained literal password values. Treat these as exposed; do not reuse them.
- Replace with private local configuration or CI secret injection.
- Rotate any real signing credentials if they were ever used or published.
- Never commit keystores, API tokens, OAuth secrets or provider credentials.

This is engineering guidance, not a legal opinion. Have the final distribution model reviewed for GPL and Play policy compliance.
