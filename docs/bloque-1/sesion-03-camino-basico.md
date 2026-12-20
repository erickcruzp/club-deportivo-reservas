# Sesión 3 - Método del Camino Básico (Caja Blanca)

## Método analizado
`ReservaService.puedeReservar(int cuposDisponibles, boolean deportistaActivo, int reservasActivas)`

## Código (nodos de decisión)
1. if (cuposDisponibles <= 0) return false;  (D1)
2. if (!deportistaActivo) return false;        (D2)
3. if (reservasActivas >= 2) return false;      (D3)
4. return true;

## Grafo de flujo (simplificado)
- N1: inicio
- N2: decisión D1 (cupos <= 0?)
- N3: decisión D2 (!activo?)
- N4: decisión D3 (reservas >= 2?)
- N5: return false (por cupos)
- N6: return false (por inactivo)
- N7: return false (por límite)
- N8: return true
- N9: fin

Aristas: N1->N2, N2->N5 (sí), N2->N3 (no), N3->N6 (sí), N3->N4 (no), N4->N7 (sí), N4->N8 (no), N5->N9, N6->N9, N7->N9, N8->N9.

## Complejidad ciclomática
V(G) = P + 1 = 3 decisiones + 1 = **4**.
También V(G) = E - N + 2 = 11 - 9 + 2 = 4.

## Caminos independientes (4)
1. N1-N2-N5-N9 (sin cupos) -> CP01
2. N1-N2-N3-N6-N9 (inactivo) -> CP02
3. N1-N2-N3-N4-N7-N9 (límite reservas) -> CP03
4. N1-N2-N3-N4-N8-N9 (éxito) -> CP04/CP05

## Cobertura
Los 5 casos CP01-CP05 cubren los 4 caminos independientes (CP04 y CP05 ejercitan el mismo camino con distinto valor límite válido). Cobertura de sentencias/ramas: 100% para este método.
