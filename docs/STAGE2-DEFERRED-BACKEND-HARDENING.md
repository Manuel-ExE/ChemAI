# Stage 2 — Deferred backend hardening (NOT implemented)

Stage 2 keeps the existing ChemAI Cloudflare Worker integration **exactly as
deployed**. No backend changes are made in this stage. The items below are
recorded for a later review and are intentionally **not** implemented now.

## Current state (as deployed, unchanged)

- Endpoint: `https://chemai-backend.ilomuanyaobi.workers.dev/chat`
- Models: text `@cf/zai-org/glm-4.7-flash`, vision
  `@cf/meta/llama-3.2-11b-vision-instruct`, image
  `@cf/black-forest-labs/flux-2-klein-4b`
- Authentication: **none** (the Worker accepts anonymous POST requests).
- CORS: `Access-Control-Allow-Origin: *`.
- Limits in Worker code: `max_tokens 900`, `temperature 0.4`, message ≤ 6000
  chars, image data URL ≤ 14,200,000 chars, history capped at the last 8 turns.

## Deferred items (do NOT implement in Stage 2)

1. **Cloudflare Turnstile** — add a challenge to reduce automated abuse.
2. **Shared token / secret header** — require an app-level token on requests so
   only the ChemAI app can call the Worker.
3. **Rate limiting** — per-IP / per-token throttling and quotas.
4. **CORS restriction** — replace `*` with an allow-list if a web client is
   added.
5. **Request size / content validation tightening** — server-side image size and
   MIME enforcement is present; revisit thresholds.

## Why deferred

- Changing any of the above alters the deployed Worker, its auth requirements or
  its contract, which Stage 2 must not do.
- The client keeps the network code isolated in `data/ai/` and
  `ui/screens/tutor/`, so these protections can be added later without touching
  the offline learning features.

## Impact if adopted later

- Adding Turnstile or a shared token requires a client change (send the token)
  and a Worker change (verify it). Both must ship together to avoid breaking the
  app, so they are scheduled as a dedicated stage.
