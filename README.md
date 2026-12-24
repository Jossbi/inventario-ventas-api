# 📦 Inventario y Ventas API

[![CI](https://github.com/Jossbi/inventario-ventas-api/actions/workflows/ci.yml/badge.svg)](https://github.com/Jossbi/inventario-ventas-api/actions/workflows/ci.yml) ![Java](https://img.shields.io/badge/Java_17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white) ![JUnit](https://img.shields.io/badge/JUnit_5-25A162?style=for-the-badge&logo=junit5&logoColor=white) ![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

API REST de inventario y ventas hecha como proyecto personal de portafolio, con una arquitectura por capas clara y fácil de explicar.

## ✨ Qué hace

- CRUD de **productos** y **clientes**.
- Registro de **ventas**, con cálculo de subtotal y total.
- **Descuento automático del stock**; si no alcanza, la venta se rechaza.
- Validación de datos y manejo global de errores.
- Control de concurrencia básico con `@Version`.
- Pruebas unitarias con JUnit 5, Mockito y AssertJ, ejecutadas automáticamente con GitHub Actions en cada cambio.
- Colección de Postman lista para probar.
- Configuración por variables de entorno, sin credenciales en el repositorio.

## 🧱 Arquitectura

```text
Controller → Service → Repository → JPA / Hibernate → PostgreSQL
```

## 📂 Contenido

| Carpeta | Qué hay |
|---|---|
| [`inventario-ventas-api/`](inventario-ventas-api) | Código, base de datos, Postman e instrucciones completas para ejecutarla: [README del proyecto](inventario-ventas-api/README.md) |
| [`docs/`](docs) | Resumen de un sistema de gestión de fuerza comercial que desarrollé en un empleo anterior (solo la descripción; el código es privado) |

## 👩‍💻 Autora

**Jossbell Cruz** · Desarrolladora de software · [github.com/Jossbi](https://github.com/Jossbi)
