package pe.edu.iesptecnojuliaca.clubdeportivo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.ReservaService;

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
}
