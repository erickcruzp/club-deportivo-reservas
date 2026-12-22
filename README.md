# Club Deportivo - SPORTZONE (Futbol, Basquet, Voley)

Proyecto academico de la UD **Testing y Automatizacion de Pruebas Funcionales**.
Incluye frontend web SPORTZONE + API REST Spring Boot + pruebas (JUnit, MockMvc, Selenium E2E, POM, TestNG DataProvider, H2/JdbcTemplate).

## Como ejecutar
1. Pruebas JUnit + BD (Sesiones 3,4,6,15):
   ```bash
   .\mvnw.cmd test
   ```
2. Pruebas TestNG + DataProvider (Sesion 14):
   ```bash
   .\mvnw.cmd test -Ptestng
   ```
3. Pruebas E2E Selenium + POM (Sesiones 12-13):
   ```bash
   .\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=chrome
   ```
4. Levantar la app y ver el index:
   ```bash
   .\mvnw.cmd spring-boot:run
   ```
   Abrir: `http://localhost:8080/`

## Endpoints
- `GET /canchas` (filtro: `?deporte=Futbol|Basquet|Voley`)
- `GET /canchas/{id}`
- `GET /api/reservas/evaluar?idDeportista=1&cuposDisponibles=2&reservasActivas=0`
- `GET /api/reservas/costo?idCancha=1&horas=2`
- `GET /api/reservas/detalle?idDeportista=1&idCancha=1&horas=2`

## Estructura
- `src/main/resources/static/`: frontend SPORTZONE (`index.html`, `styles.css`, `app.js`)
- `src/main/java/.../controller|service|repository|model|dto`: backend
- `src/main/resources/schema.sql`, `data.sql`: BD H2 en memoria
- `src/test/java/...`: JUnit 5 + MockMvc + BD
- `src/test/java/.../e2e/`: Selenium E2E y POM (`pages/BasePage`, `HomePage`, `ReservaPOME2ETest`)
- `src/test/java/.../ReservaServiceNGTest.java`: TestNG + DataProvider
- `postman/club-deportivo.postman_collection.json`: coleccion Postman/Newman
- `docs/bloque-1`, `docs/bloque-2`, `docs/bloque-3`: evidencias

## Mapeo con el silabo
- **Bloque 1 (1-6):** plan/casos, JUnit AAA, MockMvc, Postman/Newman, mini-sistema. Ver `docs/bloque-1/`.
- **Bloque 2 (7-12):** UI web, localizadores, Selenium WebDriver, waits, validaciones, E2E. Ver `docs/bloque-2/`.
- **Bloque 3 (13-16):** Page Object Model (POM), TestNG + DataProvider, pruebas con BD H2/JdbcTemplate, proyecto final integrado. Ver `docs/bloque-3/`.

Notas:
- `*E2ETest` se ejecutan con `-Pe2e` (excluidas de `mvn test`).
- `*NGTest` se ejecutan con `-Ptestng`.
