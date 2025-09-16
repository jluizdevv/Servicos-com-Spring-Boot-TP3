package com.example.TP3.controller;

import com.example.TP3.model.Funcionario;
import com.example.TP3.repository.FuncionarioRepository;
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
public class FuncionarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FuncionarioRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    private Funcionario funcionario;

    @BeforeEach
    public void setup() {
        repository.deleteAll();
        funcionario = new Funcionario("Maria", "Diretor", 8000.0);
        funcionario = repository.save(funcionario);
    }


    @Test
    public void testGetAllFuncionarios() throws Exception {
        mockMvc.perform(get("/funcionarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Maria"));
    }


    @Test
    public void testGetFuncionarioById() throws Exception {
        mockMvc.perform(get("/funcionarios/{id}", funcionario.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cargo").value("Diretor"));


        mockMvc.perform(get("/funcionarios/{id}", 999))
                .andExpect(status().isNotFound());
    }


    @Test
    public void testCreateFuncionario() throws Exception {
        Funcionario novo = new Funcionario("João", "Analista", 5000.0);

        mockMvc.perform(post("/funcionarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(novo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("João"));
    }


    @Test
    public void testUpdateFuncionario() throws Exception {
        funcionario.setCargo("Gerente");

        mockMvc.perform(put("/funcionarios/{id}", funcionario.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(funcionario)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cargo").value("Gerente"));


        mockMvc.perform(put("/funcionarios/{id}", 999)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(funcionario)))
                .andExpect(status().isNotFound());
    }


    @Test
    public void testDeleteFuncionario() throws Exception {
        mockMvc.perform(delete("/funcionarios/{id}", funcionario.getId()))
                .andExpect(status().isNoContent());


        mockMvc.perform(delete("/funcionarios/{id}", 999))
                .andExpect(status().isNotFound());
    }
}
