# API Contract (Placeholder)

All files under `api/openapi/` are placeholder contracts for planning. The final API contract will be supplied after the UI/design and features are approved.

Standards:
- Base path `/v1/*`.
- DTOs live in `core/api-contract`, domain models are separated from DTOs.
- UI never calls APIs directly; all calls go through Repository.
- Mock responses/fixtures are under `api/mock/`.
