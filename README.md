# Ambiensa S.A. – Sistema con JPA e Hibernate (Examen práctico, Persistencia de Datos)

Aplicación Java (Spring Boot 3.3, JPA/Hibernate, SQLite, Thymeleaf) para la inmobiliaria Ambiensa S.A. (https://www.ambiensa.com).

## Entidades (7) y relaciones
Proyecto 1–N Villa · TipoVilla 1–N Villa · Villa N–N Servicio (`villa_servicio`) · Villa 1–N Reserva · Cliente 1–N Reserva · Vendedor 1–N Reserva.

## Funcionalidad
- **CRUD de Villa** (`/villas`): crear, listar, editar y eliminar (`VillaService`, `@Transactional`).
- **Consultas JPQL** (`VillaRepository`, `ReservaRepository`, pantalla `/`): parámetros nombrados, JOIN FETCH, UPDATE masivo, GROUP BY.
- **Filtrado + ordenamiento + paginación** (`VillaRepository.buscarPaginado`, `Pageable`, 3 por página).

## Ejecutar
Requiere JDK 21 y Maven 3.9+.
```
mvn spring-boot:run      # http://localhost:8080  (CRUD en /villas)
```
SQLite crea `ambiensa.db` y **Flyway** aplica las migraciones de `src/main/resources/db/migration` al arrancar (solo las pendientes):

| Migración | Contenido |
|---|---|
| `V1__esquema_inicial.sql` | 8 tablas con claves foráneas, `NOT NULL` y `UNIQUE` (código de villa) |
| `V2__datos_ejemplo.sql` | 2 proyectos, 9 villas, 3 servicios, 2 clientes, 2 vendedores, 3 reservas |
| `V3__version_en_villa.sql` | columna `version` para el control optimista (`@Version`) |

Hibernate no toca el esquema (`ddl-auto=none`). La base se conserva entre ejecuciones; para reiniciar con los datos de ejemplo borra `ambiensa.db*`. `DataLoader` quedó desactivado (se activa con `ambiensa.dataloader=true`).

**Control optimista:** `Villa` tiene `@Version`; si dos usuarios editan la misma villa, el segundo ve un aviso de conflicto en lugar de sobrescribir el cambio.
