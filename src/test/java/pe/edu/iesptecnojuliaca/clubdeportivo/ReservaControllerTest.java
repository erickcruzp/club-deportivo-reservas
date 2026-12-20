package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ReservaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void debeAutorizarReservaDeportistaActivo() throws Exception {
        // idDeportista 1 = Luis Quispe (Futbol, activo)
        mockMvc.perform(get("/api/reservas/evaluar")
                        .param("idDeportista", "1")
                        .param("cuposDisponibles", "2")
                        .param("reservasActivas", "0"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("AUTORIZADA")));
    }

    @Test
    void debeDenegarReservaDeportistaInactivo() throws Exception {
        // idDeportista 2 = Ana Mamani (Basquet, inactivo)
        mockMvc.perform(get("/api/reservas/evaluar")
                        .param("idDeportista", "2")
                        .param("cuposDisponibles", "2")
                        .param("reservasActivas", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("DENEGADA")));
    }

    @Test
    void debeDenegarReservaSinCupos() throws Exception {
        mockMvc.perform(get("/api/reservas/evaluar")
                        .param("idDeportista", "3")
                        .param("cuposDisponibles", "0")
                        .param("reservasActivas", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void debeDenegarReservaDeportistaInexistente() throws Exception {
        mockMvc.perform(get("/api/reservas/evaluar")
                        .param("idDeportista", "99")
                        .param("cuposDisponibles", "1")
                        .param("reservasActivas", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void debeCalcularCostoFutbol() throws Exception {
        mockMvc.perform(get("/api/reservas/costo")
                        .param("idCancha", "1")
                        .param("horas", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ok").value(true))
                .andExpect(jsonPath("$.monto").value(120.0));
    }

    @Test
    void debeCalcularCostoVoley() throws Exception {
        mockMvc.perform(get("/api/reservas/costo")
                        .param("idCancha", "3")
                        .param("horas", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.monto").value(70.0));
    }

    @Test
    void debeRechazarCostoConHorasInvalidas() throws Exception {
        mockMvc.perform(get("/api/reservas/costo")
                        .param("idCancha", "1")
                        .param("horas", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.ok").value(false));
    }

    @Test
    void debeRechazarCostoCanchaInexistente() throws Exception {
        mockMvc.perform(get("/api/reservas/costo")
                        .param("idCancha", "99")
                        .param("horas", "1"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void debeRetornarDetalleReserva() throws Exception {
        mockMvc.perform(get("/api/reservas/detalle")
                        .param("idDeportista", "1")
                        .param("idCancha", "1")
                        .param("horas", "2"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Luis Quispe")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Cancha Municipal 1")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("120.00")));
    }
}
