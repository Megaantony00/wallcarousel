# Bug e regressioni — WallCarousel

## Aperti / da verificare

- [ ] **2026-11-30 — Lock da pianificazione mentre il dispositivo è sbloccato.** Le pianificazioni
  del target Lock possono ancora scrivere `FLAG_LOCK` da sbloccato e causare un breve flash del
  keyguard. La rotazione è stata corretta in 1.14; questo percorso va verificato e, se confermato,
  spostato allo spegnimento come il refresh da rotazione.
- [ ] **2026-11-30 — Refresh del Lock se il processo viene ucciso.** Se l'app viene terminata
  mentre il dispositivo è sbloccato, il refresh del Lock allo spegnimento non parte. Il Lock si
  aggiorna al successivo avvio dell'app o alla successiva rotazione con lock visibile. Da
  verificare su un ciclo di memoria bassa.

## Chiusi

- [x] **2026-11-26 — Flash della lock screen durante rotazioni rapide con carosello Lock.**
  Causa: `reapplyCurrent()` aggiornava anche il Lock mentre il dispositivo era sbloccato.
  Correzione: da sbloccato si aggiorna solo la Home; il Lock si aggiorna allo spegnimento
  (`ACTION_SCREEN_OFF`) o quando la rotazione avviene con keyguard visibile. File:
  `WallCarouselApplication.kt`. Verifica: cinque rotazioni rapide, id del wallpaper Lock
  invariato e sole scritture Home (`which=5`); spegnimento schermo, Lock aggiornato alla
  variante verticale (crop 1800×2880).
- [x] **2026-11-26 — Miniatura “Oni” sgranata.** Causa: render della miniatura alla dimensione
  esatta della card, con aliasing sulle linee sottili. Correzione: render a 2× (max 1024 px) e
  riduzione da Compose. File: `LibraryScreen.kt`, `WallpaperPreviewLoader.kt`. Verifica visiva
  prima/dopo.
- [x] **2026-11-26 — Anteprima verticale con rapporto 3:4 invece del display reale 5:8.**
  Correzione: `ScreenGeometry.kt` legge le metriche reali del display e l'editor usa lo stesso
  rapporto del wallpaper applicato. File: `ScreenGeometry.kt`, `WallpaperEditorScreen.kt`.
  Verifica visiva su 1800×2880.
