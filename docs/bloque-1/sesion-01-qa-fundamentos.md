# Sesión 1 - Fundamentos de QA, QC y Testing

## Contexto
Proyecto: **Club Deportivo - Sistema de Reservas** (Fútbol, Básquet y Vóley).
Dominio elegido para diferenciar del caso de biblioteca: gestión de canchas y reservas deportivas.

## QA vs QC vs Testing
- **QA (Quality Assurance):** define el proceso para prevenir defectos (convenciones, revisiones, definición de listo, checklist de PR).
- **QC (Quality Control):** verifica que el producto cumpla requisitos (revisión de endpoints, validación de respuestas).
- **Testing:** ejecuta casos para detectar defectos (JUnit, MockMvc, Postman/Newman).

## Tipos de pruebas aplicadas al proyecto
- **Unitarias:** `ReservaServiceTest`, `CanchaServiceTest` (reglas de negocio aisladas).
- **Integración/API:** `CanchaControllerTest`, `ReservaControllerTest` (MockMvc + contexto Spring).
- **Funcionales (manual/Postman):** colección `postman/club-deportivo.postman_collection.json`.

## Criterios de aceptación (base)
- El endpoint `/canchas` lista las 3 canchas (Fútbol, Básquet, Vóley).
- El endpoint `/canchas/{id}` devuelve la cancha solicitada.
- Una reserva se autoriza solo si hay cupos, el deportista está activo y tiene < 2 reservas activas.
- Si no cumple reglas, el API responde 400 con mensaje de denegación.
