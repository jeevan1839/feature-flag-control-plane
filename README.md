# Feature Flag Control Plane

A Spring Boot feature flag evaluation service that demonstrates platform-style backend design: targeting rules, percentage rollout, deterministic bucketing, audit-friendly responses, and clear domain boundaries.

## What This Demonstrates

- Open/closed design for adding new targeting constraints.
- Deterministic rollout using stable hash buckets.
- Separation between flag repository, evaluator, and HTTP API.
- Useful decision metadata for debugging production rollout issues.

## Run

```powershell
mvn spring-boot:run
```

## Example Request

```http
POST /flags/new-checkout/evaluate
Content-Type: application/json

{
  "userId": "user-100",
  "country": "IN",
  "plan": "PRO"
}
```

