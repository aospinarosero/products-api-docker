# Products API - Docker

API REST para gestión de productos y categorías, desplegada con Docker.

## Tecnologías

- Java 17 + Spring Boot 3.4
- MySQL 8
- Docker & Docker Compose
- Arquitectura Hexagonal

---

## Estructura del Proyecto

```
products-api/
├── docker/                 # Scripts de base de datos
├── postman/                # Colección para pruebas
├── src/                    # Código fuente Java
├── Dockerfile              # Imagen de la aplicación
├── docker-compose.yml      # Orquestación de contenedores
└── pom.xml                 # Dependencias Maven
```

---

## Archivos Principales

| Archivo | Descripción |
|---------|-------------|
| `Dockerfile` | Construye la imagen de la aplicación Spring Boot usando multi-stage build |
| `docker-compose.yml` | Define y orquesta 2 servicios: MySQL y la aplicación |
| `pom.xml` | Configuración de Maven con las dependencias del proyecto |
| `docker/init.sql` | Script SQL que crea las tablas e inserta datos iniciales |
| `postman/` | Colección de Postman y especificación OpenAPI para probar la API |

---

## Cómo Ejecutar

```bash
# Levantar contenedores
docker-compose up -d --build

# Verificar estado
docker ps

# Ver logs
docker-compose logs -f

# Detener
docker-compose down
```

---

## Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/categories` | Listar categorías |
| POST | `/api/categories` | Crear categoría |
| GET | `/api/categories/{id}` | Obtener categoría |
| PUT | `/api/categories/{id}` | Actualizar categoría |
| DELETE | `/api/categories/{id}` | Eliminar categoría |
| GET | `/api/products` | Listar productos |
| POST | `/api/products` | Crear producto |
| GET | `/api/products/{id}` | Obtener producto |
| PUT | `/api/products/{id}` | Actualizar producto |
| DELETE | `/api/products/{id}` | Eliminar producto |

---

## Base de Datos

**2 tablas relacionadas:**

- `categories`: 7 columnas (id, name, description, active, display_order, icon_url, created_at)
- `products`: 11 columnas (id, name, description, price, stock, available, rating, image_url, release_date, created_at, updated_at, category_id)

**Tipos de datos:** BIGINT, VARCHAR, TEXT, BOOLEAN, INT, DECIMAL, DOUBLE, DATE, DATETIME
