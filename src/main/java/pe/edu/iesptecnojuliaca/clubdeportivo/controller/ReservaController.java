package pe.edu.iesptecnojuliaca.clubdeportivo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.ReservaService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping("/evaluar")
    public ResponseEntity<String> evaluarReserva(
            @RequestParam Long idDeportista,
            @RequestParam int cuposDisponibles,
            @RequestParam int reservasActivas) {

        boolean autorizada = reservaService.evaluarReservaPorId(idDeportista, cuposDisponibles, reservasActivas);

        if (autorizada) {
            return ResponseEntity.ok("Reserva AUTORIZADA para la cancha deportiva");
        } else {
            return ResponseEntity.badRequest().body("Reserva DENEGADA: revise cupos, estado o límite de reservas");
        }
    }

    @GetMapping("/costo")
    public ResponseEntity<Map<String, Object>> calcularCosto(
            @RequestParam int idCancha,
            @RequestParam int horas) {

        double monto = reservaService.calcularMonto(idCancha, horas);
        Map<String, Object> body = new HashMap<>();
        if (monto < 0) {
            body.put("ok", false);
            body.put("mensaje", "Datos inválidos para calcular el costo (cancha u horas incorrectas)");
            return ResponseEntity.badRequest().body(body);
        }
        body.put("ok", true);
        body.put("idCancha", idCancha);
        body.put("horas", horas);
        body.put("monto", monto);
        body.put("mensaje", "Monto total: S/ " + String.format("%.2f", monto));
        return ResponseEntity.ok(body);
    }

    @GetMapping("/detalle")
    public ResponseEntity<String> detalle(
            @RequestParam Long idDeportista,
            @RequestParam int idCancha,
            @RequestParam int horas) {
        double monto = reservaService.calcularMonto(idCancha, horas);
        if (monto < 0) {
            return ResponseEntity.badRequest().body("No se pudo generar el detalle: datos inválidos");
        }
        return ResponseEntity.ok(reservaService.detalleReserva(idDeportista, idCancha, horas));
    }
}
