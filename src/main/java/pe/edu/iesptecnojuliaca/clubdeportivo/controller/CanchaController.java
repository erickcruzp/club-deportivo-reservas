package pe.edu.iesptecnojuliaca.clubdeportivo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
    public List<Cancha> canchas() {
        return canchaService.listarCanchas();
    }

    @GetMapping("/canchas/{id}")
    public Cancha obtenerCancha(@PathVariable int id) {
        return canchaService.obtenerCancha(id);
    }
}
