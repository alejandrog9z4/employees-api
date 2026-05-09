# Employees API

API REST para gestión de empleados, construida con Spring Boot y orientada a un challenge técnico backend.

## Stack Tecnológico

![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F?logo=springboot&logoColor=white)
![Spring MVC](https://img.shields.io/badge/Spring%20Web%20MVC-Framework-6DB33F?logo=spring&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-Hibernate-59666C?logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white)
![Swagger](https://img.shields.io/badge/OpenAPI%2FSwagger-Docs-85EA2D?logo=swagger&logoColor=black)
![JUnit5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white)
![Mockito](https://img.shields.io/badge/Mockito-Testing-78A641)
![JaCoCo](https://img.shields.io/badge/JaCoCo-Coverage-BD1E1E)
![Docker](https://img.shields.io/badge/Docker-Containers-2496ED?logo=docker&logoColor=white)
![Docker Compose](https://img.shields.io/badge/Docker%20Compose-Orchestration-1D63ED?logo=docker&logoColor=white)

## Funcionalidad Implementada

- CRUD de empleados
- Búsqueda por nombre completo (coincidencia parcial, case-insensitive)
- Manejo global de errores (`400`, `404`, `500`)
- Documentación OpenAPI/Swagger
- Carga inicial de datos desde `data.sql` (seed de prueba)
- Tests unitarios con cobertura alta

## Estructura del Proyecto

```text
src/main/java/com/example/employees
├── config
├── controller
├── exception
├── mapper
├── model
│   ├── dto
│   ├── entity
│   └── enums
├── repository
└── service
```

## Diagrama de Arquitectura

```mermaid
flowchart LR
    Client["Cliente (Postman / Frontend)"] --> Controller["EmployeeController"]
    Controller --> Service["EmployeeServiceImp"]
    Service --> Mapper["EmployeeMapper"]
    Service --> Repository["EmployeeRepository"]
    Repository --> DB["MySQL (employee)"]
    Service --> Exception["EmployeeGlobalException"]
```

## Flujo de Petición

```mermaid
sequenceDiagram
    participant C as Cliente
    participant CT as Controller
    participant S as Service
    participant R as Repository
    participant DB as MySQL

    C->>CT: HTTP Request
    CT->>S: Lógica de negocio
    S->>R: Consulta/Persistencia
    R->>DB: SQL
    DB-->>R: Resultado
    R-->>S: Entidad(es)
    S-->>CT: DTO(s)
    CT-->>C: HTTP Response
```

## Endpoints Principales

Base path: `/employees`

- `GET /employees` - Lista solo empleados activos
- `GET /employees/{id}` - Busca un empleado activo por id
- `GET /employees/search?name=...` - Busca empleados activos por nombre completo
- `POST /employees` - Crea uno o varios empleados (retorna `201`)
- `PUT /employees/{id}` - Actualiza un empleado activo
- `DELETE /employees/{id}` - Soft delete: actualiza `active=false` (retorna `204`)

Swagger UI:

- `http://localhost:8080/swagger-ui.html`

OpenAPI JSON:

- `http://localhost:8080/v3/api-docs`

## Documentación y Colecciones

- Documentación Swagger/OpenAPI exportada: `docs/`
- Colección de Postman: `collection/`

### Generar archivo Swagger/OpenAPI

Con la app corriendo en `localhost:8080`, ejecuta:

```bash
./scripts/generate-swagger.sh
```

Salida generada:

- `docs/openapi.json`

## Evidencias

![Evidencia 01](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 2.57.19 p.m..png>)
![Evidencia 02](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 2.59.58 p.m..png>)
![Evidencia 03](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.00.11 p.m..png>)
![Evidencia 04](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.09.41 p.m..png>)
![Evidencia 05](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.11.17 p.m..png>)
![Evidencia 06](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.16.15 p.m..png>)
![Evidencia 07](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.16.23 p.m..png>)
![Evidencia 08](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.16.42 p.m..png>)
![Evidencia 09](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.16.54 p.m..png>)
![Evidencia 10](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 3.23.57 p.m..png>)
![Evidencia 11](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 5.35.25 p.m..png>)
![Evidencia 12](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 6.12.29 p.m..png>)
![Evidencia 13](<src/main/resources/static/evidences/Screenshot 2026-05-08 at 6.12.42 p.m..png>)

## Endpoints de Actuator

Base path: `/actuator`

- `GET /actuator/health`
- `GET /actuator/info`
- `GET /actuator/metrics`

## Modelo de Datos (Employee)

Campos principales:

- `id`
- `firstName`
- `middleName`
- `lastName`
- `secondLastName`
- `age`
- `sex`
- `birthDate` (request/response en formato `dd-MM-yyyy`)
- `position`
- `createdAt` (timestamp automático)
- `active`

## Variables de Entorno

Definir antes de ejecutar:

- `DATASOURCE_URL`
- `DATASOURCE_USERNAME`
- `DATASOURCE_PASSWORD`

Ejemplo:

```bash
export DATASOURCE_URL="jdbc:mysql://localhost:3306/employees_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=America/Mexico_City"
export DATASOURCE_USERNAME="root"
export DATASOURCE_PASSWORD="root"
```

## Ejecución Local

### 1) Requisitos

- Java 17
- MySQL 8
- Maven (opcional, se recomienda wrapper)

### 2) Crear base de datos (opcional)

Si no usas `createDatabaseIfNotExist=true`, crea la BD manualmente:

```sql
CREATE DATABASE employees_db;
```

### 3) Ejecutar proyecto

```bash
./mvnw spring-boot:run
```

La API quedará disponible en:

- `http://localhost:8080`

## Inicialización de Datos

El proyecto ejecuta `src/main/resources/data.sql` al arrancar con:

- `spring.sql.init.mode=always`
- `spring.jpa.defer-datasource-initialization=true`
- `spring.jpa.hibernate.ddl-auto=create-drop`

Esto carga registros de prueba automáticamente en `employee`.

## Ejecutar Tests y Cobertura

```bash
./mvnw test
```

Reporte JaCoCo:

- HTML: `target/site/jacoco/index.html`
- CSV: `target/site/jacoco/jacoco.csv`

## Docker

### Build de imagen

```bash
./mvnw clean package
docker build -t employee-app:1.0.0 .
```

### Ejecutar contenedor

```bash
docker run --rm -p 8080:8080 \
  -e DATASOURCE_URL="jdbc:mysql://host.docker.internal:3306/employees_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=America/Mexico_City" \
  -e DATASOURCE_USERNAME="root" \
  -e DATASOURCE_PASSWORD="root" \
  employee-app:1.0.0
```

## Estado del Challenge

Actualmente el proyecto incluye:

- API funcional con endpoints principales
- Soft delete (`active=false`) en `DELETE`
- Listados y búsqueda filtrados por empleados activos
- Documentación Swagger
- Manejo de excepciones estándar
- Datos seed
- Cobertura de tests superior al 80%

Sugerencias de cierre:

- Normalizar nombres/typos de campos y métodos
- Alinear `server.port` en configuración
- Completar y validar `docker-compose.yml`
- Agregar pruebas de integración con base real o Testcontainers

## Git Workflow

Se sigue un flujo basado en Git Flow:

- `main`: rama estable para entregas.
- `develop`: rama de integración de cambios.
- `feature/<scope>`: ramas para desarrollo de funcionalidades.
- `release/<version>`: preparación de versión para entrega.
- `hotfix/<scope>`: correcciones urgentes sobre versión estable.

Flujo de trabajo recomendado:

1. Crear rama desde `develop`:
   - `git checkout develop`
   - `git checkout -b feature/employee-soft-delete`
2. Hacer commits pequeños y descriptivos:
   - `git commit -m "feat: implement soft delete for employees"`
3. Subir cambios y abrir PR hacia `develop`.
4. Ejecutar validaciones antes de merge:
   - `./mvnw clean test`
5. Para entrega, crear `release/*` desde `develop` y finalmente fusionar a `main`.

## GitHub Actions (CI/CD)

Se agregó el workflow:

- `.github/workflows/main.yml`

Eventos que lo ejecutan:

- `push` a ramas `main` y `master`
- `pull_request` hacia `main`

Qué valida/publica el pipeline:

1. Checkout del repositorio.
2. Configuración de Java 17 (Zulu) con cache de Maven.
3. Configuración de Docker Buildx.
4. Login a Docker Hub con secretos.
5. `mvn clean`
6. `mvn install`
7. `mvn package`
8. Build y push de imagen Docker.

Secrets requeridos en GitHub:

- `DOCKER_USERNAME`
- `DOCKER_PASSWORD`

## Autor

Proyecto desarrollado para challenge técnico backend.
