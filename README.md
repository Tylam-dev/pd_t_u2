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
SQLite crea `ambiensa.db`; al iniciar se recrea y `DataLoader` inserta datos de ejemplo (2 proyectos, 9 villas, 3 reservas…).
