package pe.edu.iesptecnojuliaca.clubdeportivo.service;

import org.springframework.stereotype.Service;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Cancha;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Deportista;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.CanchaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.DeportistaRepository;

import java.util.Optional;

@Service
public class ReservaService {

    private final DeportistaRepository deportistaRepository;
    private final CanchaRepository canchaRepository;

    public ReservaService(DeportistaRepository deportistaRepository, CanchaRepository canchaRepository) {
        this.deportistaRepository = deportistaRepository;
        this.canchaRepository = canchaRepository;
    }

    /**
     * Regla de negocio: una reserva es válida si hay disponibilidad,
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
            return false;
        }

        Deportista deportista = deportistaOpt.get();
        return puedeReservar(cuposDisponibles, deportista.isActivo(), reservasActivas);
    }

    /**
     * Calcula el monto total de la reserva (horas * tarifa por hora de la cancha).
     * Retorna -1 si los datos son inválidos.
     */
    public double calcularMonto(int idCancha, int horas) {
        if (horas <= 0) {
            return -1;
        }
        Cancha cancha = canchaRepository.buscarPorId(idCancha);
        if (cancha == null) {
            return -1;
        }
        return cancha.getTarifaHora() * horas;
    }

    public String detalleReserva(Long idDeportista, int idCancha, int horas) {
        Optional<Deportista> depOpt = deportistaRepository.buscarPorId(idDeportista);
        Cancha cancha = canchaRepository.buscarPorId(idCancha);
        String nombreDep = depOpt.map(Deportista::getNombre).orElse("Desconocido");
        String nombreCancha = (cancha != null) ? cancha.getNombre() : "Cancha no encontrada";
        double monto = calcularMonto(idCancha, horas);
        return "Deportista: " + nombreDep + " | Cancha: " + nombreCancha + " | Horas: " + horas + " | Monto: S/ " + String.format("%.2f", monto);
    }
}
