package com.example.TP3.controller;

import com.example.TP3.model.Fornecedor;
import com.example.TP3.repository.FornecedorRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class FornecedorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FornecedorRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    private Fornecedor fornecedor;

    @BeforeEach
    public void setup() {
        repository.deleteAll();
        fornecedor = repository.save(new Fornecedor("Fornecedor A", "contato@fornecedor.com", "Produto X"));
    }

    @Test
    public void testCRUD() throws Exception {

        mockMvc.perform(get("/fornecedores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Fornecedor A"));


        mockMvc.perform(get("/fornecedores/{id}", fornecedor.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.produtoFornecido").value("Produto X"));


        Fornecedor novo = new Fornecedor("Fornecedor B", "contato2@fornecedor.com", "Produto Y");
        mockMvc.perform(post("/fornecedores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(novo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Fornecedor B"));


        fornecedor.setProdutoFornecido("Produto Z");
        mockMvc.perform(put("/fornecedores/{id}", fornecedor.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fornecedor)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.produtoFornecido").value("Produto Z"));


        mockMvc.perform(delete("/fornecedores/{id}", fornecedor.getId()))
                .andExpect(status().isNoContent());
    }
}
