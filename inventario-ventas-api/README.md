# inventario-ventas-api

API REST de inventario y ventas desarrollada como **proyecto personal/demostrativo para portafolio de Developer Junior**.

El objetivo es demostrar una implementación backend clara y defendible con Java, Spring Boot, JPA, PostgreSQL, validaciones, manejo de errores, pruebas unitarias y consumo mediante Postman.

> **Importante:** este proyecto no representa experiencia laboral real. Es un proyecto personal creado para demostrar conocimientos técnicos.

## Tecnologías

- Java 17
- Spring Boot 3.5.16
- Spring Web
- Spring Data JPA / Hibernate
- Bean Validation
- PostgreSQL
- Maven
- JUnit 5 + Mockito + AssertJ
- Postman
- Git / GitHub

Spring Boot 3.5.16 requiere Java 17 o superior y Maven 3.6.3 o superior. La aplicación utiliza Java 17 como versión objetivo.

## Funcionalidades

- CRUD de productos.
- CRUD de clientes.
- Registro de ventas.
- Cálculo automático de subtotal y total.
- Descuento automático del stock al registrar una venta.
- Validación de datos de entrada.
- Rechazo de ventas con stock insuficiente.
- Manejo global de errores.
- Persistencia en PostgreSQL.
- Control de concurrencia básico mediante `@Version` en productos.
- Pruebas unitarias de servicios.
- Colección Postman.
- Configuración mediante variables de entorno.
- Sin credenciales reales dentro del repositorio.

## Arquitectura

El proyecto sigue una arquitectura por capas sencilla:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
JPA / Hibernate
    ↓
PostgreSQL
```

Las entidades representan la persistencia, los DTOs representan el contrato HTTP, los servicios contienen las reglas de negocio y los controladores exponen los endpoints REST.

### Responsabilidades

- **controller:** recibe solicitudes HTTP y devuelve respuestas.
- **dto:** objetos de entrada/salida de la API; evita exponer directamente las entidades.
- **service:** reglas de negocio, transacciones, cálculo de totales y control de stock.
- **repository:** acceso a datos mediante Spring Data JPA.
- **entity:** modelo persistente y relaciones entre tablas.
- **exception:** excepciones de negocio y manejo global de errores.
- **config:** configuración web, en este caso CORS para desarrollo local.

## Modelo de datos

```text
clients 1 ─────── N sales 1 ─────── N sale_items N ─────── 1 products
```

- Un cliente puede tener muchas ventas.
- Una venta pertenece a un cliente.
- Una venta tiene uno o varios detalles.
- Cada detalle apunta a un producto.
- El precio utilizado en el detalle se guarda como `unit_price`, de modo que una venta conserva el precio aplicado aunque el precio actual del producto cambie posteriormente.

## Estructura

```text
inventario-ventas-api/
├── database/
│   ├── README.md
│   └── schema.sql
├── postman/
│   └── inventario-ventas-api.postman_collection.json
├── src/
│   ├── main/
│   │   ├── java/com/example/inventarioventasapi/
│   │   │   ├── config/
│   │   │   │   └── WebConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── ClientController.java
│   │   │   │   ├── ProductController.java
│   │   │   │   └── SaleController.java
│   │   │   ├── dto/
│   │   │   │   ├── ClientRequest.java
│   │   │   │   ├── ClientResponse.java
│   │   │   │   ├── ProductRequest.java
│   │   │   │   ├── ProductResponse.java
│   │   │   │   ├── SaleItemRequest.java
│   │   │   │   ├── SaleItemResponse.java
│   │   │   │   ├── SaleRequest.java
│   │   │   │   └── SaleResponse.java
│   │   │   ├── entity/
│   │   │   │   ├── Client.java
│   │   │   │   ├── Product.java
│   │   │   │   ├── Sale.java
│   │   │   │   └── SaleItem.java
│   │   │   ├── exception/
│   │   │   │   ├── ApiError.java
│   │   │   │   ├── BusinessException.java
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── repository/
│   │   │   │   ├── ClientRepository.java
│   │   │   │   ├── ProductRepository.java
│   │   │   │   └── SaleRepository.java
│   │   │   ├── service/
│   │   │   │   ├── ClientService.java
│   │   │   │   ├── ProductService.java
│   │   │   │   └── SaleService.java
│   │   │   └── InventarioVentasApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/inventarioventasapi/service/
│           ├── ClientServiceTest.java
│           ├── ProductServiceTest.java
│           ├── SaleServiceAdditionalTest.java
│           └── SaleServiceTest.java
├── .env.example
├── .gitignore
├── docker-compose.yml
├── pom.xml
└── README.md
```

## Requisitos

- JDK 17 instalado.
- Maven 3.6.3 o superior.
- PostgreSQL 15+ recomendado, o Docker Desktop para levantar PostgreSQL mediante `docker compose`.
- Postman opcional para probar manualmente la API.

Comprueba las versiones:

```bash
java -version
mvn -version
```

## Configuración de PostgreSQL

### Opción A: PostgreSQL instalado localmente

Crea una base llamada `inventario_ventas` y ejecuta `database/schema.sql`.

Por ejemplo, desde `psql`:

```sql
CREATE DATABASE inventario_ventas;
```

Luego:

```bash
psql -U postgres -d inventario_ventas -f database/schema.sql
```

### Opción B: Docker

Copia `.env.example` como `.env` y reemplaza los valores de ejemplo por credenciales locales.

```bash
cp .env.example .env
```

Luego:

```bash
docker compose up -d
```

> `.env` está excluido por `.gitignore`. No subas ese archivo a GitHub.

## Variables de entorno

La aplicación utiliza estas variables:

| Variable | Uso | Ejemplo local |
|---|---|---|
| `DB_URL` | URL JDBC de PostgreSQL | `jdbc:postgresql://localhost:5432/inventario_ventas` |
| `DB_USERNAME` | Usuario de BD | `postgres` |
| `DB_PASSWORD` | Contraseña de BD | valor local, no versionado |
| `SERVER_PORT` | Puerto HTTP | `8080` |

Ejemplo en Linux/macOS:

```bash
export DB_URL="jdbc:postgresql://localhost:5432/inventario_ventas"
export DB_USERNAME="postgres"
export DB_PASSWORD="TU_VALOR_LOCAL"
export SERVER_PORT="8080"
```

En Windows PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/inventario_ventas"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="TU_VALOR_LOCAL"
$env:SERVER_PORT="8080"
```

## Ejecutar el proyecto

Desde la raíz:

```bash
mvn clean test
```

Si las pruebas pasan, inicia la API:

```bash
mvn spring-boot:run
```

La API quedará disponible en:

```text
http://localhost:8080
```

Spring Boot documenta `mvn spring-boot:run` como la forma de ejecutar la aplicación mediante Maven.

## Endpoints

### Productos

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/products` | Listar productos |
| GET | `/api/products/{id}` | Obtener producto |
| POST | `/api/products` | Crear producto |
| PUT | `/api/products/{id}` | Actualizar producto |
| DELETE | `/api/products/{id}` | Eliminar producto |

### Clientes

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/clients` | Listar clientes |
| GET | `/api/clients/{id}` | Obtener cliente |
| POST | `/api/clients` | Crear cliente |
| PUT | `/api/clients/{id}` | Actualizar cliente |
| DELETE | `/api/clients/{id}` | Eliminar cliente |

### Ventas

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/sales` | Listar ventas |
| GET | `/api/sales/{id}` | Obtener venta |
| POST | `/api/sales` | Registrar venta |

No se permite modificar ni eliminar una venta en esta versión para mantener el alcance del proyecto pequeño y evitar problemas de auditoría de stock.

## Ejemplos

### Crear producto

`POST /api/products`

```json
{
  "name": "Teclado mecánico",
  "description": "Teclado USB para oficina",
  "price": 45.90,
  "stock": 20
}
```

Respuesta `201 Created`:

```json
{
  "id": 1,
  "name": "Teclado mecánico",
  "description": "Teclado USB para oficina",
  "price": 45.90,
  "stock": 20
}
```

### Crear cliente

`POST /api/clients`

```json
{
  "name": "Ana Pérez",
  "email": "ana.perez@example.com",
  "phone": "0990000000"
}
```

### Registrar venta

`POST /api/sales`

```json
{
  "clientId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

La API obtiene el precio actual del producto, calcula el subtotal, suma los subtotales, reduce el stock y persiste la venta dentro de una transacción.

Ejemplo de respuesta `201 Created`:

```json
{
  "id": 1,
  "clientId": 1,
  "clientName": "Ana Pérez",
  "saleDate": "2026-10-05T09:30:00",
  "total": 91.80,
  "items": [
    {
      "productId": 1,
      "productName": "Teclado mecánico",
      "quantity": 2,
      "unitPrice": 45.90,
      "subtotal": 91.80
    }
  ]
}
```

### Error de validación

Si se intenta crear un producto inválido:

```json
{
  "name": "",
  "price": 0,
  "stock": -1
}
```

La respuesta esperada es `400 Bad Request`, con detalles por campo similares a:

```json
{
  "timestamp": "2026-10-05T09:35:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Hay errores de validación en la solicitud",
  "path": "/api/products",
  "fieldErrors": [
    { "field": "name", "message": "El nombre es obligatorio" },
    { "field": "price", "message": "El precio debe ser mayor que 0" },
    { "field": "stock", "message": "El stock no puede ser negativo" }
  ]
}
```

### Error de stock

Si se solicitan más unidades de las disponibles, la API devuelve `400 Bad Request` y no persiste la venta:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Stock insuficiente para el producto 1. Disponible: 2, solicitado: 5"
}
```

## Control de stock

La regla de negocio está en `SaleService`:

1. Busca el cliente.
2. Busca cada producto.
3. Comprueba `stock >= quantity`.
4. Calcula `subtotal = precio × cantidad`.
5. Reduce el stock.
6. Calcula el total.
7. Persiste la venta y sus detalles.

El método está marcado con `@Transactional`. Si ocurre una excepción antes de completar la operación, la transacción puede revertirse y evitar que quede una venta parcialmente registrada.

Además, `Product` utiliza `@Version` para un control optimista básico. Esto permite detectar modificaciones concurrentes del mismo producto y responder con `409 Conflict` en caso de conflicto.

## Validaciones

Se utiliza Bean Validation en los DTOs:

- `@NotBlank` para textos obligatorios.
- `@Email` para emails.
- `@Size` para limitar longitud.
- `@NotNull` para campos obligatorios.
- `@DecimalMin` para precios.
- `@PositiveOrZero` para stock.
- `@Positive` para cantidades e IDs.
- `@NotEmpty` para exigir al menos un detalle de venta.

Esto evita mezclar reglas de entrada HTTP con las entidades de persistencia.

## Manejo de errores

`GlobalExceptionHandler` centraliza respuestas para:

- `ResourceNotFoundException` → `404 Not Found`.
- `BusinessException` → `400 Bad Request`.
- Errores de validación → `400 Bad Request`.
- Conflictos de integridad de BD → `409 Conflict`.
- Conflictos de concurrencia optimista → `409 Conflict`.
- Errores inesperados → `500 Internal Server Error`.

## Pruebas

Las pruebas unitarias se enfocan en la capa de servicios usando JUnit 5 y Mockito.

Casos incluidos:

- Crear producto correctamente.
- Buscar producto inexistente.
- Rechazar email de cliente duplicado.
- Crear venta y calcular el total.
- Reducir stock después de una venta válida.
- Rechazar una venta por stock insuficiente.
- Verificar que una venta inválida no se persiste.

Ejecutar:

```bash
mvn test
```

Para revisar el resultado detallado:

```bash
mvn test
```

Los reportes quedan en `target/surefire-reports/`.

## Integración continua

El repositorio incluye `.github/workflows/ci.yml`. En cada `push` a `main`/`develop` y en los pull requests hacia `main`, GitHub Actions configura Java 17 y ejecuta `mvn clean test`.

## Postman

Importa:

```text
postman/inventario-ventas-api.postman_collection.json
```

La colección contiene ejemplos para:

- CRUD de productos.
- CRUD de clientes.
- Registro y consulta de ventas.
- Validación de datos.
- Prueba de stock insuficiente.

Recomendación para una demostración: primero crea un cliente y un producto, luego registra una venta y vuelve a consultar el producto para mostrar que el stock disminuyó.

## Seguridad y secretos

No se almacenan contraseñas, tokens ni credenciales reales en el repositorio.

- Las credenciales se obtienen mediante variables de entorno.
- `.env` está en `.gitignore`.
- `.env.example` contiene solamente marcadores que deben reemplazarse localmente.
- No deben colocarse credenciales reales en `application.properties`.

Antes de publicar el repositorio conviene revisar:

```bash
git status
git diff
```

Y buscar accidentalmente secretos antes del primer `push`.

## Decisiones técnicas para explicar en entrevista

### ¿Por qué Spring Boot?

Porque simplifica la creación de APIs REST Java mediante autoconfiguración, starters y un servidor embebido. Para este proyecto permite concentrarse en la lógica de negocio sin configurar manualmente todo el stack web.

### ¿Por qué JPA?

Porque permite mapear objetos Java a tablas relacionales y trabajar con repositorios, relaciones y transacciones sin escribir SQL CRUD repetitivo para cada operación.

### ¿Por qué separar DTOs de entidades?

Para controlar qué información entra y sale de la API y evitar acoplar directamente el contrato HTTP al modelo de persistencia.

### ¿Cómo manejas las relaciones?

`Sale` tiene una relación `ManyToOne` con `Client` y una relación `OneToMany` con `SaleItem`. Cada `SaleItem` tiene una relación `ManyToOne` con `Product`.

### ¿Cómo controlas el stock?

La validación está en el servicio de ventas. Antes de persistir, se comprueba que el stock disponible sea suficiente; luego se descuenta la cantidad dentro de una transacción.

### ¿Por qué `@Transactional`?

Porque registrar una venta implica varias operaciones relacionadas. La intención es que se completen como una unidad: venta, detalles y actualización de stock.

### ¿Qué mejorarías?

Como siguientes pasos: autenticación/autorización con Spring Security y JWT, paginación y filtros, migraciones con Flyway, pruebas de integración con Testcontainers, documentación OpenAPI/Swagger, auditoría de cambios y una estrategia más avanzada para concurrencia de stock.

## Uso de asistentes de IA

Durante el desarrollo de proyectos personales es válido utilizar asistentes como **Codex, Claude Code o Cursor** para investigar conceptos, generar borradores de código, proponer refactorizaciones, detectar errores, crear pruebas y ayudar con documentación.

El uso responsable implica que el desarrollador:

1. Comprenda el código que incorpora.
2. Revise manualmente imports, dependencias, consultas, validaciones y reglas de negocio.
3. Ejecute el proyecto y las pruebas.
4. Verifique el comportamiento de los endpoints con herramientas como Postman.
5. Corrija errores encontrados durante la ejecución.
6. No introduzca credenciales, tokens o información sensible en prompts o archivos públicos.
7. Sea capaz de explicar en una entrevista las decisiones técnicas del proyecto.

En este proyecto, la IA debe considerarse una herramienta de apoyo al desarrollo y no un sustituto de la revisión técnica del desarrollador.

## Qué NO pretende demostrar este proyecto

No pretende ser un sistema empresarial completo ni simular experiencia laboral. Es un proyecto personal enfocado en demostrar fundamentos de backend: diseño de API REST, persistencia relacional, validaciones, transacciones, reglas de negocio, pruebas y buenas prácticas básicas de Git.

## Mejoras futuras

- Spring Security + JWT.
- Roles y permisos.
- Swagger / OpenAPI.
- Flyway para versionado de BD.
- Testcontainers para pruebas de integración con PostgreSQL real.
- Paginación y filtros de productos/clientes/ventas.
- Endpoint de reporte de ventas.
- Auditoría de usuario y fecha.
- Dockerfile para empaquetar la API.
- CI con GitHub Actions.
- Logs estructurados y métricas.

## Licencia

Proyecto personal/demostrativo. Puedes adaptarlo para tu portafolio. Si lo publicas, conserva la indicación de que se trata de un proyecto personal y revisa el contenido antes de presentarlo como parte de una postulación.
