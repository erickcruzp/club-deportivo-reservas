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
}
