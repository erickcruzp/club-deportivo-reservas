package pe.edu.iesptecnojuliaca.clubdeportivo.service;

import org.springframework.stereotype.Service;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Deportista;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.DeportistaRepository;

import java.util.Optional;

@Service
public class ReservaService {

    private final DeportistaRepository deportistaRepository;

    public ReservaService(DeportistaRepository deportistaRepository) {
        this.deportistaRepository = deportistaRepository;
    }

    /**
     * Regla de negocio (Bloque 1): una reserva es válida si hay disponibilidad,
     * el deportista está activo y no supera el máximo de 2 reservas activas.
     */
    public boolean puedeReservar(int cuposDisponibles, boolean deportistaActivo, int reservasActivas) {
        if (cuposDisponibles <= 0) {
            return false;
        }
        if (!deportistaActivo) {
            return false;
        }
        if (reservasActivas >= 2) {
            return false;
        }
        return true;
    }

    /**
     * Valida la reserva buscando al deportista por ID (usa el repositorio).
     */
    public boolean evaluarReservaPorId(Long idDeportista, int cuposDisponibles, int reservasActivas) {
        Optional<Deportista> deportistaOpt = deportistaRepository.buscarPorId(idDeportista);

        if (deportistaOpt.isEmpty()) {
            System.out.println("El deportista con ID " + idDeportista + " no existe.");
            return false;
        }

        Deportista deportista = deportistaOpt.get();
        return puedeReservar(cuposDisponibles, deportista.isActivo(), reservasActivas);
    }
}
