# Sesión 5 - Pruebas de Integración y API (Postman)

## Pruebas de integración (Spring Boot Test + MockMvc)
- `CanchaControllerTest`: verifica GET `/canchas` y GET `/canchas/{id}` (JSON, status 200, datos de Fútbol/Básquet/Vóley).
- `ReservaControllerTest`: verifica GET `/api/reservas/evaluar` para casos autorizado/denegado (200/400).

## Colección Postman
Archivo: `postman/club-deportivo.postman_collection.json`

Requests incluidos:
1. Listar canchas (200, 3 elementos, incluye Fútbol)
2. Obtener cancha Básquet (id=2)
3. Obtener cancha Vóley (id=3)
4. Reserva autorizada (deportista activo)
5. Reserva denegada (deportista inactivo)
6. Reserva denegada (sin cupos)

Cada request incluye tests en JavaScript (pm.test) para status y cuerpo.

## Ejecución manual
1. Levantar la app: `.\mvnw.cmd spring-boot:run`
2. Importar la colección en Postman y ejecutar el runner.
