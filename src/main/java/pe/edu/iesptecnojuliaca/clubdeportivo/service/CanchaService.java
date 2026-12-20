package pe.edu.iesptecnojuliaca.clubdeportivo.service;

import org.springframework.stereotype.Service;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Cancha;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.CanchaRepository;

import java.util.List;

@Service
public class CanchaService {

    private final CanchaRepository canchaRepository;

    public CanchaService(CanchaRepository canchaRepository) {
        this.canchaRepository = canchaRepository;
    }

    public List<Cancha> listarCanchas() {
        return canchaRepository.listar();
    }

    public Cancha obtenerCancha(int id) {
        return canchaRepository.buscarPorId(id);
    }
}
