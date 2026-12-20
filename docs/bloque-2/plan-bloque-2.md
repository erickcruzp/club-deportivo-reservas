# Bloque 2 (Sesiones 7 a 12) - Automatización funcional con Selenium

## Objetivo
Automatizar pruebas funcionales E2E del flujo de reservas deportivas (Fútbol, Básquet, Vóley) usando Selenium, manteniendo la lógica y pruebas del Bloque 1.

## Plan por sesión (según sílabo)
| Sesión | Tema | Entregable propuesto (deportes) |
|---:|---|---|
| 7 | Intro a pruebas funcionales / Selenium IDE | Grabar flujo: abrir catálogo, filtrar por deporte (Fútbol) y consultar disponibilidad. |
| 8 | Selenium WebDriver, instalación y cross-browser | Configurar WebDriver (Chrome/Edge/Firefox) y ejecutar smoke test del home/catálogos. |
| 9 | Localizadores (id, css, xpath) | Mapear localizadores de filtros de deporte (Fútbol/Básquet/Vóley), tarjetas de cancha y botón reservar. |
| 10 | Interacciones (clic, escribir, seleccionar) | Automatizar formulario: seleccionar deporte, elegir cancha, ingresar datos, enviar reserva. |
| 11 | Localizadores avanzados / select | Manejo de selects (deporte/horario), elementos dinámicos y validación de tarjeta de cancha. |
| 12 | Esperas (implícitas/explícitas/fluidas) | Sincronizar carga de resultados y mensaje de confirmación/denegación con esperas explícitas. |

## Pre-requisito técnico (para implementar Bloque 2)
Agregar una capa web (Thymeleaf/HTML) con:
- Página de catálogo de canchas con filtro por deporte.
- Formulario de reserva (deportista, cancha, horario) que consuma la regla de `ReservaService`.
- Mensajes visibles de "Reserva AUTORIZADA / DENEGADA" para validación E2E.

## Criterio de aceptación E2E
- Dado un deportista activo con cupos, al reservar una cancha de Fútbol el sistema muestra confirmación.
- Dado un deportista inactivo o sin cupos, el sistema muestra denegación.
- El filtro por deporte muestra solo canchas de Básquet/Vóley según selección.
