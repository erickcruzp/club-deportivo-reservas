# Sesión 6 - Automatización de colecciones con Newman

## Objetivo
Ejecutar la colección Postman por línea de comandos para integrarla a un flujo reproducible/CI.

## Requisito
- Node.js + Newman instalados (`npm install -g newman`).

## Comando
Con la aplicación corriendo en `http://localhost:8080`:
```bash
newman run postman/club-deportivo.postman_collection.json
```

## Evidencia esperada
- 6 requests ejecutados
- Asserts de status y cuerpo en verde (autorizada/denegada, listado de canchas Fútbol-Básquet-Vóley).

## Nota
En este entorno no se ejecutó Newman por no contar con Node/Newman instalado; la colección queda lista y las mismas reglas están cubiertas por las pruebas de integración MockMvc (`ReservaControllerTest`, `CanchaControllerTest`) que sí pasan en `mvnw test`.
