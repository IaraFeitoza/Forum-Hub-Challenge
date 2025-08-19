package com.alura.forumhub.controller;

import com.alura.forumhub.model.Curso;
import com.alura.forumhub.model.Topico;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.repository.CursoRepository;
import com.alura.forumhub.repository.TopicoRepository;
import com.alura.forumhub.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
@ActiveProfiles("test")
@Transactional
public class TopicoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    private Usuario usuario;
    private Curso curso;

    @BeforeEach
    void setUp() {
        // Criar usuário de teste
        usuario = new Usuario("Teste Usuario", "teste@email.com", "123456");
        usuarioRepository.save(usuario);

        // Criar curso de teste
        curso = new Curso("Java Básico", "Programação");
        cursoRepository.save(curso);
    }

    @Test
    @WithMockUser
    void deveRetornarListaDeTopicos() throws Exception {
        // Criar um tópico de teste
        Topico topico = new Topico("Título de teste", "Mensagem de teste para o tópico", usuario, curso);
        topicoRepository.save(topico);

        mockMvc.perform(get("/topicos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @WithMockUser
    void deveRetornarTopicoQuandoBuscarPorId() throws Exception {
        // Criar um tópico de teste
        Topico topico = new Topico("Título de teste", "Mensagem de teste para o tópico", usuario, curso);
        topicoRepository.save(topico);

        mockMvc.perform(get("/topicos/{id}", topico.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Título de teste"));
    }

    @Test
    @WithMockUser
    void deveRetornar404QuandoTopicoNaoExistir() throws Exception {
        mockMvc.perform(get("/topicos/999"))
                .andExpect(status().isNotFound());
    }
}

