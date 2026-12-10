# MIDI Unchained

### Free your gear. One phone. Every controller. No more fighting your cables.

> **Status: idea stage.** Nothing here is built yet. This README describes where we're headed. Come help us get there.

---

## Are you tired of this?

🎛️ You bought a controller with **beautiful endless knobs**... and the app treats them like regular knobs that run out at 127.

🎹 Your keyboard plays the *MIDI input* when you wanted it to play the *keys*.

🥁 Your drum kit sends one set of note numbers, your game wants another, and the "mapper" is a maze of tiny menus.

🔌 You've got **too many cables, too many devices, and none of them are talking to each other.**

Every MIDI app has its own mapper. Every mapper is different. Every one was built by one person for their own gear. You're not doing it wrong. **MIDI mapping is just broken.**

---

## There's a better way.

**MIDI Unchained** is an Android app that sits in the middle and makes your gear behave.

Plug your devices into your phone. Tell the app what each control *should* do. Every other app sees one clean, well-behaved MIDI device.

**Fix it once. It works everywhere.**

---

## How it works

```
 [ Pad controller ] ─┐
 [ Keyboard       ] ─┼──►  MIDI UNCHAINED  ──►  one virtual MIDI port  ──►  any app
 [ Drum kit       ] ─┘     (translate, merge,                          └──►  hardware MIDI out
                            route, remap)
```

1. **Plug in** with USB-C. A powered hub is recommended.
2. **Pick a profile** for each device, or create one by moving the controls.
3. **Play.** Other apps just see a controller that works.

No changes to other apps are needed.

---

## Planned features

- **Per-control mapping.** Every knob, pad and key gets its own rule, not one function per knob.
- **Endless-knob support.** Absolute knobs can be turned into endless clicks, and relative ones are understood.
- **Learn by wiggling.** Tap what you want to control, move the hardware, done.
- **Merge devices.** Combine a pad, keyboard and drums into one device, with each source kept distinguishable.
- **Split and layer.** Different key ranges can do different jobs.
- **Live MIDI monitor.** See exactly what each device sends, so you're never guessing.
- **Hardware MIDI out.** Route to a USB-to-DIN interface for older gear and controllers.
- **Shareable profiles.** Plain JSON files that anyone can write and share.
- **Undo.** Because everyone fat-fingers a binding eventually.

---

## Built for real problems

These are the cases that started this project:

- Using a **wireless pad controller** and a keyboard as one instrument with an FM-1 emulator, with a phone as the screen
- Playing **Rock Band** with an electronic drum kit through a MIDI out
- Making an **endless-knob controller** work with software that expects 0 to 127
- Getting two devices to behave as **one device**

Have another? [Open an issue.](../../issues)

---

## Community profiles

The big idea: **someone maps a device once, and everyone with that device benefits.**

A profile describes a device's controls (what is an endless knob, what is a pad, what note each pad sends) and sensible default rules. Profiles are small JSON files, easy to write and review.

*(Profile format coming soon. See `docs/profile-format.md`.)*

---

## Roadmap

- [ ] **M1 Engine:** message parsing, rules (absolute to relative, remap, filter), tests
- [ ] **M2 Plumbing:** one device in, virtual port out, basic monitor
- [ ] **M3 Merge and route:** multiple inputs, per-device channels, split and layer
- [ ] **M4 Mapper UI:** learn mode, save and load profiles, undo
- [ ] **M5 Hardware out:** DIN MIDI out
- [ ] **M6 Community:** profile library and contribution guide

---

## What this is not

- It doesn't make sound. Other apps do that.
- It can't make an Android phone act as a USB game controller for a console.
- It can only send MIDI. If a target app ignores MIDI input, it still ignores it.

---

## Get involved

The best way to help right now is to **open an issue**:

- Tell us about a device that gives you trouble
- Share what your controller sends (a MIDI monitor log is perfect)
- Suggest a use case we haven't thought of

---

## Contributing

Contributions are welcome: code, device profiles, docs, bug reports and ideas.

- **Open an issue first** for anything big, so we can talk it through before you spend time on it.
- **Device profiles** are one of the easiest and most useful ways to help. Include a MIDI monitor log if you can.
- **Sign off your commits.** We use the [Developer Certificate of Origin](https://developercertificate.org/). Add a `Signed-off-by` line to each commit message with `git commit -s`. It confirms you wrote the change, or have the right to submit it, under this project's license.
- **Check licenses on anything you add.** Libraries and copied code must be compatible with GPL-3.0.

You keep the copyright on your contributions. They are shared under the same license as the rest of the project.

---

## License

MIDI Unchained is free software, licensed under the **GNU General Public License v3.0**. You can use, study, change and share it. If you distribute changes, they must stay open under the same license.

See [`LICENSE`](LICENSE) for the full text.

---

*Call now. Operators are standing by.* 📞
