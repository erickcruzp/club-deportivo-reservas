# Sesiones 7-8 - Pruebas Funcionales con Selenium IDE / WebDriver

## Sesión 7 (Selenium IDE - flujo grabado)
Flujo funcional a grabar (equivalente al automatizado en WebDriver):
1. Abrir `http://localhost:8080/`
2. Verificar título "Club Deportivo - Reservas" y encabezado.
3. Hacer clic en filtro "Básquet" y verificar que muestra 1 cancha.
4. Hacer clic en filtro "Todos" y verificar 3 canchas.
5. Seleccionar deportista "Luis Quispe (Fútbol) - Activo", cancha Fútbol, cupos 2, reservas 0, nombre "Luis Quispe".
6. Clic en "Evaluar reserva" y verificar mensaje "AUTORIZADA".

> Selenium IDE (extensión de navegador) puede usarse para grabar este mismo flujo. La automatización equivalente está implementada en `ReservaE2ETest.java`.

## Sesión 8 (Selenium WebDriver + cross-browser)
- Dependencia: `selenium-java 4.33.0` (Selenium Manager gestiona el driver automáticamente).
- Navegadores soportados: **Chrome** y **Edge** (ambos detectados en el equipo). Firefox no instalado (opcional).
- Ejecución headless (CI): `-Dheadless=true`.

### Comandos
```powershell
# Compilar y levantar se hace automático con @SpringBootTest (puerto aleatorio)
.\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=chrome
.\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=edge
```
