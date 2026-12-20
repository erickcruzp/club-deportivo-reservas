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
public class CanchaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void debeListarCanchas() throws Exception {
        mockMvc.perform(get("/canchas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].deporte").value("Futbol"));
    }

    @Test
    void debeObtenerCanchaPorId() throws Exception {
        mockMvc.perform(get("/canchas/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Coliseo Central"))
                .andExpect(jsonPath("$.deporte").value("Basquet"));
    }

    @Test
    void debeObtenerCanchaDeVoley() throws Exception {
        mockMvc.perform(get("/canchas/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deporte").value("Voley"))
                .andExpect(jsonPath("$.tipo").value("Arena"));
    }
}
