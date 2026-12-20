package pe.edu.iesptecnojuliaca.clubdeportivo.repository;

import org.springframework.stereotype.Repository;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Cancha;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class CanchaRepository {

    private final List<Cancha> canchas = List.of(
            new Cancha("Cancha Municipal 1", "Futbol", "Grass sintético", 60.0),
            new Cancha("Coliseo Central", "Basquet", "Loza", 45.0),
            new Cancha("Arena Juliaca", "Voley", "Arena", 35.0)
    );

    public List<Cancha> listar() {
        return canchas;
    }

    public Cancha buscarPorId(int id) {
        if (id > 0 && id <= canchas.size()) {
            return canchas.get(id - 1);
        }
        return null;
    }

    public List<Cancha> listarPorDeporte(String deporte) {
        return canchas.stream()
                .filter(c -> c.getDeporte().equalsIgnoreCase(deporte))
                .collect(Collectors.toList());
    }
}
