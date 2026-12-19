# Architecture and scope

## Current starter

```text
User-entered notes
        |
        v
MainActivity (native Android UI)
        |
        v
Private SharedPreferences on device
```

The starter stores only text entered by the user. It requests no overlay, accessibility, screen-capture, network, or game-process permissions.

## Intended safe evolution

```text
Permitted, versioned reference data --> importer and validation --> local read-only catalog
                                                                      |
Android app --> manual draft planner ---------------------------------+
           --> practice drills
           --> post-match reflection and optional manual statistics
```

Keep the core experience useful offline. Any future analytics should operate only on data the user entered or data obtained through an explicitly authorized export/API. Show source and version for reference information, and distinguish observed data from estimates.

## Explicit non-goals

- Reading process memory, private game files, or internal game APIs.
- Capturing or parsing live gameplay to infer hidden or opponent state.
- Automating taps, movement, or other game input.
- Providing tactical callouts or decision support during live matches.
- Circumventing anti-cheat, platform restrictions, or game terms.
