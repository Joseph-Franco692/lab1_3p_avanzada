package com.example.lab1_3p;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PedidoController.class)
class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PedidoService pedidoService;

    @Test
    void should_return_pedidos_pendientes() throws Exception {
        // Arrange: given(pedidoService.obtenerPorEstado("PENDIENTE"))
        //          .willReturn(List.of(new Pedido(1L, "Ana", 25.0, "PENDIENTE")));
        given(pedidoService.obtenerPorEstado("PENDIENTE"))
                .willReturn(List.of(new Pedido(1L, "Ana", 25.0, "PENDIENTE")));

        // Act: mockMvc.perform(get("/api/pedidos").param("estado", "PENDIENTE"))
        // Assert: .andExpect(status().isOk())
        //         .andExpect(jsonPath("$[0].cliente").value("Ana"));
        mockMvc.perform(get("/api/pedidos").param("estado", "PENDIENTE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cliente").value("Ana"));
    }

    @Test
    void should_create_pedido_end_to_end() throws Exception {
        // Arrange
        Pedido nuevo = new Pedido("Sofía", 60.0, "PENDIENTE");
        given(pedidoService.crearPedido(org.mockito.ArgumentMatchers.any(Pedido.class)))
                .willReturn(new Pedido(2L, "Sofía", 60.0, "PENDIENTE"));

        // Act & Assert (Hacemos un POST enviando el objeto en formato JSON)
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/pedidos")
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content("{\"cliente\":\"Sofía\",\"total\":60.0,\"estado\":\"PENDIENTE\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cliente").value("Sofía"));
    }



}
