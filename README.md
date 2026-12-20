# Club Deportivo - Sistema de Reservas (Bloque 1)

Proyecto base para la Unidad Didáctica **Testing y Automatización de Pruebas Funcionales** (IV ciclo, 2026-II).
Tema: reservas de canchas deportivas (**Fútbol, Básquet y Vóley**).

## Stack
- Java 21, Spring Boot 4.0.8 (spring-boot-starter-webmvc)
- JUnit 5 (jupiter), Spring Boot Test / MockMvc
- Maven (wrapper incluido)

## Estructura
- `model/` -> `Cancha`, `Deportista`
- `repository/` -> datos en memoria (lista fija de canchas y deportistas)
- `service/` -> `CanchaService`, `ReservaService` (regla de negocio de reservas)
- `controller/` -> API REST (`/canchas`, `/api/reservas/evaluar`)
- `src/main/resources/static/` -> UI web (catálogo + formulario de reserva)
- `src/test/` -> unitarias + integración (MockMvc) + E2E Selenium (`*E2ETest`)
- `postman/` -> colección Postman/Newman

## Ejecutar pruebas
```bash
.\mvnw.cmd test
```

## Ejecutar la aplicación
```bash
.\mvnw.cmd spring-boot:run
```
Endpoints:
- `GET /canchas` - lista de canchas (Futbol, Basquet, Voley)
- `GET /canchas/{id}` - detalle de cancha
- `GET /api/reservas/evaluar?idDeportista=1&cuposDisponibles=2&reservasActivas=0`

## Plan de trabajo en 2 bloques (6 + 6) - según sílabo

### Bloque 1 (Sesiones 1 a 6) - Fundamentos y diseño de pruebas
| Sesión | Tema (sílabo) | Entregable en este proyecto |
|---:|---|---|
| 1 | Introducción a QA/QC/Testing, tipos de pruebas y automatización | `docs/bloque-1/sesion-01-qa-fundamentos.md` (conceptos y alcance) |
| 2 | Diseño de casos de prueba (caja negra, valores límite, particiones) | `docs/bloque-1/sesion-02-casos-prueba.md` (casos CP01-CP08) |
| 3 | Método del camino básico y cobertura de código | `docs/bloque-1/sesion-03-camino-basico.md` (grafo/CC de `ReservaService.puedeReservar`) |
| 4 | Pruebas unitarias (Arrange-Act-Assert) con JUnit 5 | `ReservaServiceTest`, `CanchaServiceTest` |
| 5 | Pruebas de integración y API (Postman) | `CanchaControllerIT`, `ReservaControllerIT`, colección Postman |
| 6 | Scripts y colecciones en Postman, automatizar con Newman | `postman/club-deportivo.postman_collection.json` + comando Newman |

### Bloque 2 (Sesiones 7 a 12) - Automatización funcional con Selenium (implementado)
| Sesión | Tema (sílabo) | Entregable en este proyecto |
|---:|---|---|
| 7 | Intro a pruebas funcionales / Selenium IDE | Flujo funcional documentado + equivalente automatizado |
| 8 | Selenium WebDriver, instalación y cross-browser | `ReservaE2ETest` (Chrome/Edge, headless) con `-Pe2e` |
| 9 | Localizadores (id, css, xpath) | Localizadores por id/css/xpath sobre catálogo y formulario |
| 10 | Interacciones (clic, escribir, seleccionar) | Filtros por deporte + formulario de reserva |
| 11 | Localizadores avanzados / select | `Select` para deportista/cancha + validación de tarjetas |
| 12 | Esperas (implícitas/explícitas/fluidas) | `WebDriverWait` + `ExpectedConditions` (sin sleeps fijos) |

Docs: `docs/bloque-2/`. UI: `src/main/resources/static/index.html`. Prueba: `src/test/java/.../e2e/ReservaE2ETest.java`.

## Ejecutar pruebas E2E (Bloque 2)
```bash
.\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=chrome
.\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=edge
```
Requiere Google Chrome o Microsoft Edge instalado (Selenium Manager descarga el driver automáticamente).

## Regla de negocio probada
Una reserva se **autoriza** cuando: hay cupos disponibles (`> 0`), el deportista está **activo** y tiene **menos de 2** reservas activas. En cualquier otro caso se **deniega**.
