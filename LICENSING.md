# Licensing

This project is an unofficial port of NeoForge's in-game configuration screen to other mod loaders. It is not
affiliated with, endorsed by or supported by NeoForged, MinecraftForge, or the authors of the projects listed below.

The project as a whole is licensed under the Mozilla Public License 2.0, see `LICENSE`. Individual files may be
covered by a different license where their file header states so; the sections below list every such case.

Changes made to copied files are marked with a comment of the form `// <Project>: ...` so that the original and the
modified parts stay distinguishable.

## NeoForge

The files below are derived from NeoForge and remain under the GNU Lesser General Public License v2.1 only, as
declared by their original headers (`Copyright (c) NeoForged and contributors`,
`SPDX-License-Identifier: LGPL-2.1-only`). Changes made here are marked with `// Neo Configuration Screen Port: ...`.

- `net/neoforged/neoforge/client/gui/ConfigurationScreen.java` is derived from NeoForge 1.21.1, using Forge Config API
  Port's environment-neutral adaptation as the starting point.
- `net/neoforged/neoforge/common/TranslatableEnum.java` is the enum translation hook the screen calls.
- `net/neoforged/neoforge/client/gui/IConfigScreenFactory.java` ships one copy per loader module, because its
  `ModContainer` parameter comes from the loader.

The `neoforge.configuration.uitext.*` translation keys in `assets/neoconfigurationscreenport/lang` are taken from
NeoForge's own language files where NeoForge translates them; the remaining texts are completed for this project. All of
these language files stay under the same license.

The full license text is shipped with every jar as `LICENSE-LGPL-2.1.md`.

## Written for this project

`OptionsSubScreen.java` and `ConfigOptionsList.java` are 1.20.1 adaptations written for this project rather than
copies of NeoForge or Minecraft sources; they are licensed under the Mozilla Public License 2.0.

## Forge Config API Port

No Forge Config API Port source file is copied into this repository; it is a compile and runtime dependency of the
Fabric module. If code is adapted from it (https://github.com/Fuzss/forge-config-api-port) later, that code stays
under the Mozilla Public License 2.0 with its original copyright notice.