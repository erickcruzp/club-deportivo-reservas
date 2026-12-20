package pe.edu.iesptecnojuliaca.clubdeportivo.repository;

import org.springframework.stereotype.Repository;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Deportista;

import java.util.List;
import java.util.Optional;

@Repository
public class DeportistaRepository {

    // Simulamos deportistas registrados en el club
    private final List<Deportista> deportistas = List.of(
            new Deportista(1L, "Luis Quispe", "Futbol", true),
            new Deportista(2L, "Ana Mamani", "Basquet", false),
            new Deportista(3L, "Carlos Huanca", "Voley", true)
    );

    public List<Deportista> listar() {
        return deportistas;
    }

    public Optional<Deportista> buscarPorId(Long id) {
        return deportistas.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst();
    }
}
