# Gut-Instinct

On-device behavioral-pattern discovery, task gap detection, and workflow automation engine powered by on-device Gemini Nano and Accessibility monitoring.

## Architecture

- **Contextual Coach (`contextual-coach/`)**: Native Kotlin Android application (`com.secondguess.app`) providing:
  - Background accessibility observation of foreground transitions.
  - Strict privacy sandboxing: denylist for sensitive apps (banking, password managers, healthcare).
  - Ephemeral on-device **Gemini Nano** analysis of task friction without cloud AI or API keys.
  - User approval checkpoints before any automation or shortcut is executed.
  - Sanitized workflow metadata synchronization with Firestore.

## Repository Structure

- `contextual-coach/`: Android Studio project with the `AccessibilityService`, `PatternEngine`, `ContextGuard` (sensitive-app filter) and `WorkflowExecutor`. Setup steps are in [its README](contextual-coach/README.md).
- `mishmash/`: small Node service that reports this app's rules to the exocortex.
- `.github/workflows/ci.yml`: automatic checks on every pull request and on `main`.

## Check that it works

Needs JDK 17 or newer and Android SDK Platform 35.

```
cd contextual-coach
./gradlew assembleDebug testDebugUnitTest lintDebug
```

On Windows PowerShell use `.\gradlew.bat`. The Node service has its own test: `node --test mishmash/delegate.test.mjs`, run from the repository root.
