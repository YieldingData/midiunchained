# Contributing to MIDI Unchained

Thanks for helping. Code, device profiles, docs, bug reports and ideas are all welcome.

## Before you start
- Open an issue first for anything big, so we can talk it through.
- Check existing issues to avoid duplicates.

## Sign off your commits
We use the Developer Certificate of Origin (https://developercertificate.org/).
Add a sign-off to each commit:

    git commit -s -m "Your message"

This adds a `Signed-off-by` line confirming you wrote the change, or have the right to submit it, under this project's license (GPL-3.0).

## Licenses
Anything you add (libraries, copied code) must be compatible with GPL-3.0. If you're unsure, ask in the issue.

## Adding a device profile
1. Use a MIDI monitor app to record what each control on your device sends.
2. Add your findings to `docs/devices.md` using the template there.
3. Open a pull request or an issue with your notes. We can help turn it into a profile.

## Code
The `core/` module is plain Kotlin with no Android dependencies, so it can be built and tested on any computer. Keep it that way.

## Be kind
Be respectful and patient. Many contributors are learning.
