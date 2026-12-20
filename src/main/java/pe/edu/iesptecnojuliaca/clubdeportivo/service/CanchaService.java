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

    public List<Cancha> listarPorDeporte(String deporte) {
        if (deporte == null || deporte.isBlank() || deporte.equalsIgnoreCase("Todos")) {
            return canchaRepository.listar();
        }
        return canchaRepository.listarPorDeporte(deporte);
    }

    public Cancha obtenerCancha(int id) {
        return canchaRepository.buscarPorId(id);
    }
}
