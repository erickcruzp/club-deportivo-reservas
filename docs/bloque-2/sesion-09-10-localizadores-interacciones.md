# Sesiones 9-10 - Localizadores e Interacciones

## Sesión 9 - Localizadores
Ejemplos usados en `ReservaE2ETest`:
- Por `id`: `titulo-principal`, `contador-canchas`, `filtro-basquet`, `form-reserva`, `resultado`
- Por `cssSelector`: `.cancha-card`, `.cancha-card .sport`
- Por `xpath`: `(//article[contains(@class,'cancha-card')])[1]//span[contains(@class,'sport')]`
- Por `className`/css: estado `resultado-ok` / `resultado-error`

## Sesión 10 - Interacciones
- `click()` en botones de filtro (Fútbol/Básquet/Vóley/Todos)
- `sendKeys()` / `clear()` en inputs (cupos, reservas, nombre)
- `Select(...).selectByValue(...)` en selects (deportista, cancha)
- `submit` vía click en `btn-reservar`
- Lectura de texto/atributos para aserciones (`getText()`, `getAttribute("class")`)
