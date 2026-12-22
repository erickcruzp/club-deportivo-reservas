# Bloque 3 - Sesiones 13 a 16

Proyecto: **Club Deportivo (SPORTZONE)** — Fútbol, Básquet, Vóley.

## Sesión 13 - Page Object Model (POM)
- `src/test/java/.../e2e/pages/BasePage.java`: utilidades (esperas, click seguro, type).
- `src/test/java/.../e2e/pages/HomePage.java`: Page Object del index (filtros, reserva, costo, contacto).
- `src/test/java/.../e2e/ReservaPOME2ETest.java`: 6 pruebas E2E usando POM.

## Sesión 14 - TestNG + DataProvider
- `src/test/java/.../ReservaServiceNGTest.java`: pruebas data-driven con `@DataProvider` (reserva, costo, regla de negocio).
- Ejecutar: `.\mvnw.cmd test -Ptestng` (profile `testng`, surefire-testng).

## Sesión 15 - Pruebas con Base de Datos (H2 + JdbcTemplate)
- `src/main/resources/schema.sql` y `data.sql`: tablas `deportistas`, `canchas`, `reservas` + datos semilla.
- `src/main/java/.../repository/ReservaDbRepository.java`: CRUD/consultas con JdbcTemplate.
- `src/test/java/.../ReservaDbTest.java`: pruebas CRUD, join por deporte, monto y restricción FK.

## Sesión 16 - Proyecto final
- Integración completa: frontend SPORTZONE + API Spring Boot + validaciones + BD H2.
- Pruebas: JUnit (servicio/controladores/BD) + Selenium E2E + POM + TestNG DataProvider.
- Comandos:
  - `.\mvnw.cmd test` (JUnit + BD)
  - `.\mvnw.cmd test -Ptestng` (TestNG DataProvider)
  - `.\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=chrome` (E2E + POM)
  - `.\mvnw.cmd spring-boot:run` y abrir `http://localhost:8080/`
