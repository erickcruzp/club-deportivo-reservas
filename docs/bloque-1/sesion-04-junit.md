# Sesión 4 - Pruebas Unitarias (JUnit 5)

## Framework
- JUnit Jupiter 5 (gestionado por Spring Boot starter test)
- Patrón **Arrange - Act - Assert**

## Clases de prueba
- `ReservaServiceTest` (8 pruebas): valida la regla de negocio de reservas (cupo, estado activo, límite de 2 reservas) y la búsqueda por ID.
- `CanchaServiceTest` (3 pruebas): valida listado y obtención de canchas por ID para Fútbol, Básquet y Vóley.
- `ClubDeportivoApplicationTests` (1 prueba): verifica que el contexto Spring levanta.

## Ejecución
```bash
.\mvnw.cmd test
```
Resultado: **19 tests, 0 failures, 0 errors** (incluye también pruebas de integración).

## Ejemplo (AAA)
```java
@Test
void noDebeReservarSinCuposDisponibles() {
    // Arrange
    DeportistaRepository repo = new DeportistaRepository();
    ReservaService servicio = new ReservaService(repo);
    // Act
    boolean resultado = servicio.puedeReservar(0, true, 0);
    // Assert
    assertFalse(resultado, "No debe reservar porque no hay cupos disponibles");
}
```
