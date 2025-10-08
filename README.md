# Seguros API

Aplicação de seguros com três tipos de plano (**Bronze**, **Silver** e **Gold**).  
Expõe uma API HTTP com documentação interativa via **Swagger UI**.

---

## 🚀 Como subir o ambiente (Docker)

Pré‑requisitos:
- [Docker](https://docs.docker.com/get-docker/)
- [Docker Compose](https://docs.docker.com/compose/)

Suba tudo em segundo plano:
```bash
docker compose up -d
```

Verifique os serviços:
```bash
docker compose ps
docker compose logs -f
```

Derrube o ambiente:
```bash
docker compose down
```

---

## 🌐 URLs

- **Base URL**: `http://localhost:8081`
- **Swagger UI**: `http://localhost:8081/swagger-ui.html`
- **OpenAPI (JSON)**: `http://localhost:8081/v3/api-docs`

Teste rápido:
```bash
curl -I http://localhost:8081/swagger-ui.html
curl http://localhost:8081/v3/api-docs | head
```

---
