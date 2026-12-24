# ADR 003: Use Managed Cloud Platforms for Deployment

- **Status:** Accepted
- **Date:** 2026-12-21

## Context

Sophia requires a cloud environment to host its backend, frontend, and PostgreSQL database.

The project aims to explore cloud deployment concepts while remaining accessible to an individual developer.

Since Sophia is a portfolio project, the infrastructure should prioritize free-tier resources and minimize operational costs.

Oracle Cloud Infrastructure was initially considered because of its Always Free resources and support for virtual machines and configurable networking. However, its current account registration process in Brazil requires a legal company name, making it unsuitable for the project's current circumstances.

## Decision

Use managed cloud platforms to host Sophia's components:

- **Vercel** for frontend hosting.
- **Render** for backend hosting, using Docker.
- **Neon** for the PostgreSQL database.
- **Cloudflare R2** for object storage, including uploaded images and PDF files.

Prioritize free-tier resources whenever possible.

## Rationale

- Allows deployment without requiring a company registration.
- Reduces the need to manage virtual machines and server infrastructure.
- Provides services with free-tier options suitable for development and portfolio demonstrations.
- Allows each application component to be deployed independently.
- Keeps Cloudflare R2 as the project's object storage solution.

## Consequences

- Less control over the underlying infrastructure compared to managing virtual machines.
- Less direct experience with VCNs, public and private subnets, and cloud network configuration.
- Reduced responsibility for server maintenance and infrastructure security.
- Each provider has its own limitations, pricing policies, and resource quotas.
- Free-tier services may introduce restrictions, such as backend inactivity, compute suspension, storage limits, or usage quotas.
- Free-tier policies and resource limits may change over time.
- Additional costs may be required as the project grows or requires better availability.
- The deployment architecture may be reconsidered if the project eventually requires more infrastructure control.