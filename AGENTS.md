# Agent index

This file is a map. It names checkouts, ports, and the file to open. It does not describe behavior. If a line here and the code disagree, the code wins; then correct this file's path or port.

The launch table is copied from `sovereign-exocortex/apps/daemon/src/mishmash-nodes.ts`. That file is the routing contract. Checkouts sit next to each other. The launcher treats a directory as the repos root when it contains `hermes-api`, `autonomous-triad`, and `pieces-for-all`.

## Family

| Launch id | Directory | Port | Role in the launch table | Mesh entry |
|---|---|---|---|---|
| `exocortexd` | `sovereign-exocortex` | 8788 | gateway | `apps/daemon/src/server.ts` |
| `hermes-api` | `hermes-api` | 3000 | device and phone tasks | `mishmash/delegate.ts` |
| `autonomous-triad` | `autonomous-triad` | 8789 | intent and review | `triad.server` |
| `pieces-for-all` | `pieces-for-all` | 39400 | local memory gateway | `src/server.ts` |
| `agent-mesh-mcp` | `agent-mesh-mcp` | 39401 | local MCP switchboard | `src/mishmash-delegate.ts` |
| `pattern-analyzer` | `pattern-analyzer` | 39402 | pattern lifecycle ranking | `src/mishmash-delegate.ts` |
| `registry-app` | `registry-app` | 39403 | SecondGuess staging | `mishmash/delegate.ts` |
| `gut-instinct` | `Gut-Instinct` | 39404 | on-device coach contract | `mishmash/delegate.mjs` |
| `tool-registry-heartbeat` | `tool-registry-heartbeat` | 39405 | scheduled tool-inventory tasks | `mishmash/delegate.mjs` |

The home proxy (often `:8787`) and PiecesOS (`:39300`) are separate local processes. They are not checkouts in this table.

## This checkout

On-disk folder is `Gut-Instinct`. The launch id and directory name in `mishmash-nodes.ts` is `gut-instinct` (port 39404, entry [`mishmash/delegate.mjs`](mishmash/delegate.mjs)). Windows path checks are case-insensitive, so this folder satisfies that lookup.

| Path | Open when the question is about |
|---|---|
| [`CLAUDE.md`](CLAUDE.md) | the 13 product invariants and the Kotlin file map. Read that file; do not work from a remembered summary of the rules. |
| [`README.md`](README.md) | short overview |
| [`contextual-coach/`](contextual-coach) | the Android Studio project |
| [`mishmash/delegate.mjs`](mishmash/delegate.mjs) | loopback delegate the exocortex gateway launches |
| [`CODEBASE_DIGEST.md`](CODEBASE_DIGEST.md) | generated digest. Prefer the Kotlin sources and `CLAUDE.md` when they disagree. |

`registry-app/contextual-coach` is a second coach tree inside the Expo repo. This checkout is the one the mesh launcher starts. The lifecycle math is `pattern-analyzer`, not this app.
