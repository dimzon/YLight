# Reference-only native engines (not compiled, not packaged)

These files are kept as a reference for the behavior/parity of the GL
visualizer ports. Nothing under `reference/` is part of the Gradle source
sets, so it is not compiled and does not enter the APK.

- `avs-native/` — the former native AVS CPU engine (`AvsEngine.java`,
  `BassAvsBeatDetector.java`), unused generated AVS EEL programs
  (`gen/AvsGen*.java`) and the bundled `.avs` presets/resources.
- `milk/` — the former MilkDrop CPU engine (`MilkEngine.java`), all
  generated MilkDrop EEL programs (`gen/MilkGen*.java`) and the bundled
  `.milk` presets.

The compiled app keeps only what the GL renderers need:
`AvsCpu`, `AvsGl`, `AvsScope`, `LineRaster`, `Eel`/`EelRuntime`,
`WinampAvsBeatDetector`, the 33 `AvsGen*` programs referenced by the GL
ports, and the single texer BMP loaded by `SeismoViz`.
