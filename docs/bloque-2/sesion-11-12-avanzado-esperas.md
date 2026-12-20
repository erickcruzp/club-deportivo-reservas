# Sesiones 11-12 - Localizadores Avanzados y Esperas

## Sesión 11 - Localizadores avanzados / Select
- Selección de `<select>` con `org.openqa.selenium.support.ui.Select` (deportista y cancha).
- XPath relativo para la primera tarjeta del catálogo.
- Filtros por deporte que cambian el DOM (se valida cantidad y contenido tras el clic).

## Sesión 12 - Esperas (sincronización)
Se usan esperas explícitas (`WebDriverWait` + `ExpectedConditions`) en lugar de esperas fijas:
- `visibilityOfElementLocated(By.id("titulo-principal"))`
- `numberOfElementsToBeMoreThan(By.cssSelector(".cancha-card"), 0)`
- `textToBePresentInElementLocated(By.id("contador-canchas"), "1")`
- `attributeContains(By.id("resultado"), "class", "resultado-ok")`

También se configura `implicitlyWait` de 2s como respaldo.

## Casos E2E automatizados
1. Carga de página principal (smoke)
2. Listado de 3 canchas (Fútbol, Básquet, Vóley)
3. Filtro por deporte (Básquet/Vóley/Todos)
4. Reserva autorizada (deportista activo - Fútbol)
5. Reserva denegada (deportista inactivo - Básquet)
6. Validación nombre obligatorio
7. Reserva autorizada (Vóley)
