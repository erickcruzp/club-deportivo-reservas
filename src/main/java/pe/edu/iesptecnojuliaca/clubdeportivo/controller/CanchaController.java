package pe.edu.iesptecnojuliaca.clubdeportivo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Cancha;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.CanchaService;

import java.util.List;

@RestController
public class CanchaController {

    private final CanchaService canchaService;

    public CanchaController(CanchaService canchaService) {
        this.canchaService = canchaService;
    }

    @GetMapping("/canchas")
    public List<Cancha> canchas(@RequestParam(required = false) String deporte) {
        if (deporte == null || deporte.isBlank()) {
            return canchaService.listarCanchas();
        }
        return canchaService.listarPorDeporte(deporte);
    }

    @GetMapping("/canchas/{id}")
    public ResponseEntity<Cancha> obtenerCancha(@PathVariable int id) {
        Cancha cancha = canchaService.obtenerCancha(id);
        if (cancha == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cancha);
    }
}
