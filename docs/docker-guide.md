# Docker & Docker Compose Guide

## Single Command Container Orchestration

Run the entire application stack:
```bash
docker-compose up --build -d
```

### Containers Managed:
1. `mysql_authenticity_db`: MySQL 8 Database with schema initialization.
2. `backend_authenticity_service`: Spring Boot REST API container.
3. `frontend_authenticity_ui`: Nginx web server serving React SPA with API proxying.

### Stopping Containers:
```bash
docker-compose down -v
```
