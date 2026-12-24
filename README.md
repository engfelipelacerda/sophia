# Sophia

**A personal knowledge and reading platform.**

Sophia is a platform designed to help readers organize their personal libraries, track their reading progress, and build a connected network of knowledge through interconnected notes.

Inspired by tools like Obsidian, Sophia aims to make reading more interactive by allowing users to create notes about books, characters, places, events, and ideas, connecting them through links and backlinks.

## Planned Features

- **Personal Library:** Organize books and manage personal reading collections.
- **External Book Integration:** Search for books and retrieve their metadata from external APIs.
- **Reading Progress:** Track reading status, current page, and completed books.
- **PDF Reader:** Upload personal PDF files, read books inside the platform, and create highlights and annotations.
- **Interconnected Notes:** Create Markdown notes and connect them using wiki-style links and backlinks.
- **Knowledge Graph:** Visualize relationships between notes and ideas.
- **Privacy and Sharing:** Keep notes private, share them publicly, or make them available to friends.
- **Friendships:** Connect with other readers and share knowledge.
- **Real-time Communication:** Exchange messages and interact with other users.
- **Notifications:** Receive updates about messages, friend requests, and shared content.

## Planned Technology Stack

- Java
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- PostgreSQL
- Cloudflare R2 (Object Storage)
- Docker
- Spring WebSocket
- REST APIs
- Oracle Cloud Infrastructure (OCI)
  - Virtual Cloud Network (VCN)
  - Public and Private Subnets
  - Virtual Machines

## Infrastructure

Sophia is planned to be deployed on Oracle Cloud Infrastructure (OCI), using its Always Free eligible resources whenever possible.

The infrastructure will be designed around a Virtual Cloud Network (VCN), with public and private subnets to separate externally accessible services from internal resources.

Docker will be used to containerize the application components, while Cloudflare R2 will provide object storage for uploaded files.

## Project Goals

Sophia aims to combine personal reading management and knowledge organization into a single platform, encouraging users to build, connect, and share knowledge.

This project is also an opportunity to explore backend development, database design, authentication, cloud infrastructure, networking, containerization, API integration, and real-time communication.