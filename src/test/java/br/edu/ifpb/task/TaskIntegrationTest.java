package br.edu.ifpb.task;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TaskIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();
    }

    @Test
    void deveCriarTarefaViaRequisicaoHttpPostEPersistirNoBanco() throws Exception {
        mockMvc.perform(post("/tarefas")
                        .param("title", "Estudar Testes de Integração")
                        .param("description", "Praticar MockMvc com Spring Boot"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/tarefas"))
                .andExpect(flash().attribute("success", "Tarefa cadastrada com sucesso."));

        List<Task> tarefas = taskRepository.findAll();
        assertEquals(1, tarefas.size());
        assertEquals("Estudar Testes de Integração", tarefas.get(0).getTitle());
        assertEquals("Praticar MockMvc com Spring Boot", tarefas.get(0).getDescription());
        assertEquals(TaskStatus.ACTIVE, tarefas.get(0).getStatus());
    }

    void deveRetornarFlashErrorQuandoCriarTarefaComTituloVazio() throws Exception {
        mockMvc.perform(post("/tarefas")
                        .param("title", "   ")
                        .param("description", "Sem título"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/tarefas"))
                .andExpect(flash().attribute("error", "O título é obrigatório."));

        assertEquals(0, taskRepository.count());
    }

    @Test
    void deveOrdenarTarefasAtivasPorPrioridadeDescendente() {
        Task normal = taskService.create("Tarefa comum", "Descrição 1");
        Task prioritaria = taskService.create("Tarefa urgente", "Descrição 2");

        taskService.togglePriority(prioritaria.getId());

        List<Task> ativas = taskService.listActive();
        assertEquals(2, ativas.size());
        assertEquals(prioritaria.getId(), ativas.get(0).getId());
        assertTrue(ativas.get(0).isPriority());
        assertEquals(normal.getId(), ativas.get(1).getId());
    }

    void deveFinalizarTarefaEExibirNaListaDeFinalizadas() throws Exception {
        Task criada = taskService.create("Implementar testes", "Cobertura completa");

        mockMvc.perform(post("/tarefas/" + criada.getId() + "/finalizar"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/tarefas"))
                .andExpect(flash().attribute("success", "Tarefa finalizada."));

        Task atualizada = taskRepository.findById(criada.getId()).orElseThrow();
        assertEquals(TaskStatus.COMPLETED, atualizada.getStatus());

        mockMvc.perform(get("/tarefas/finalizadas"))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"))
                .andExpect(model().attribute("viewTitle", "Tarefas finalizadas"))
                .andExpect(model().attribute("searchStatus", "COMPLETED"));
    }

    @Test
    void devePesquisarTarefasPorTextoEStatusUsandoQueryDoRepositorio() {
        Task t1 = taskService.create("Prova de LES", "Estudar JUnit e Playwright");
        Task t2 = taskService.create("Projeto Spring", "Finalizar endpoints");
        taskService.complete(t2.getId());

        List<Task> resultadoAtivas = taskService.search("playwright", TaskStatus.ACTIVE);
        assertEquals(1, resultadoAtivas.size());
        assertEquals(t1.getId(), resultadoAtivas.get(0).getId());

        List<Task> resultadoFinalizadas = taskService.search("spring", TaskStatus.COMPLETED);
        assertEquals(1, resultadoFinalizadas.size());
        assertEquals(t2.getId(), resultadoFinalizadas.get(0).getId());
    }
}