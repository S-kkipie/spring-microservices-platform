# spring-microservices-platform

Plataforma de microservicios **Spring Boot / Spring Cloud** (`groupId: unsa.sistemas`).
Monorepo que consolida los servicios en un solo repo (historia git preservada por subtree).

## Servicios

| Carpeta | Origen | Descripción |
|---------|--------|-------------|
| `discovery/` | discovery-spring | Servidor de descubrimiento (Eureka) |
| `service-registry/` | service-regsitry-template | Template base de servicio registrable |
| `identity/` | identity-microservice-spring | Microservicio de identidad/auth (multi-tenant) |
| `tenant/` | tenant-microservice-spring | Microservicio de gestión de tenants |
| `inventory/` | inventory-service-spring | Microservicio de inventario |
| `ldap/` | spring-ldap-service | Servicio de integración LDAP |

## Stack
Spring Boot · Spring Cloud (Eureka) · Maven · Docker Compose · PostgreSQL · LDAP

## Correr un servicio
```bash
cd <carpeta> && ./mvnw spring-boot:run
```
Cada servicio conserva su propio `pom.xml`, `Dockerfile`/`compose.yml` y wrapper Maven.
