---
name: design-documents
description: Plan or implement SystemPulse changes from design documents, using the latest versioned design as the authoritative current scope.
---

# Design documents

- `docs/design.md` without a version describes the long-term product concept and architectural direction.
- `docs/design_vX.Y.md` describes the current work slice. For implementation, select the latest versioned document.
- If the general and versioned documents conflict, the latest versioned document takes precedence.
- For non-trivial work, read the relevant sections of both documents: use the general document for context and the versioned document for scope and acceptance conditions.
- Do not implement deferred features from the general document when they are absent from the current versioned document.
- If the current versioned document lacks a required decision, ask before making a material assumption.
