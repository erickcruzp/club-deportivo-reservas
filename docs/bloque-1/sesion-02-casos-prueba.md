# Sesión 2 - Diseño de Casos de Prueba

## Técnica: Partición de equivalencias y valores límite
Regla de negocio: `puedeReservar(cuposDisponibles, deportistaActivo, reservasActivas)`
- Cupos disponibles: válido > 0 | inválido <= 0 (límite: 0,1)
- Deportista activo: válido = true | inválido = false
- Reservas activas: válido < 2 | inválido >= 2 (límite: 1,2)

## Casos de prueba (unitarios - ReservaService)
| ID | Descripción | Entradas (cupos, activo, reservas) | Esperado |
|---|---|---|---|
| CP01 | Sin cupos disponibles | (0, true, 0) | false |
| CP02 | Deportista inactivo | (1, false, 0) | false |
| CP03 | Límite de reservas alcanzado | (1, true, 2) | false |
| CP04 | Reserva exitosa (todo válido) | (1, true, 0) | true |
| CP05 | Límite inferior (1 reserva activa) | (1, true, 1) | true |

## Casos con repositorio (existencia de deportista)
| ID | Descripción | Entrada | Esperado |
|---|---|---|---|
| CP06 | Deportista inexistente | id=99, cupos=1, reservas=0 | false |
| CP07 | Deportista activo existente (Fútbol) | id=1 (Luis Quispe), cupos=2, reservas=0 | true |
| CP08 | Deportista inactivo existente (Básquet) | id=2 (Ana Mamani), cupos=2, reservas=0 | false |

## Casos API (integración)
| ID | Endpoint | Escenario | Status esperado |
|---|---|---|---|
| API01 | GET /canchas | Listar canchas | 200, 3 elementos |
| API02 | GET /canchas/2 | Cancha Básquet | 200, deporte=Basquet |
| API03 | GET /api/reservas/evaluar?idDeportista=1&cuposDisponibles=2&reservasActivas=0 | Activo con cupos | 200 AUTORIZADA |
| API04 | GET /api/reservas/evaluar?idDeportista=2&cuposDisponibles=2&reservasActivas=0 | Inactivo | 400 DENEGADA |
| API05 | GET /api/reservas/evaluar?idDeportista=3&cuposDisponibles=0&reservasActivas=0 | Sin cupos | 400 |
