package br.edu.ifpb.task;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import com.microsoft.playwright.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskSystemE2ETest {

    @LocalServerPort
    private int port;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskService taskService;

    private static Playwright playwright;
    private static Browser browser;
    private BrowserContext context;
    private Page page;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }

    @AfterAll
    static void closeBrowser() {
        playwright.close();
    }

    @BeforeEach
    void createContextAndPage() {
        taskRepository.deleteAll();
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    void closeContext() {
        context.close();
    }

    private String getBaseUrl() {
        return "http://localhost:" + port;
    }

    @Test
    void deveRedirecionarRaizParaTarefasEExibirPaginaInicial() {
        page.navigate(getBaseUrl() + "/");

        assertTrue(page.url().endsWith("/tarefas"));
        assertTrue(page.content().contains("Tarefas atuais"));
        assertTrue(page.locator("form[action='/tarefas']").isVisible());
    }

    @Test
    void deveCadastrarNovaTarefaPeloFormularioDoNavegador() {
        page.navigate(getBaseUrl() + "/tarefas");

        page.fill("form[action='/tarefas'] input[name='title']", "Entregar atividade de LES");
        page.fill("form[action='/tarefas'] input[name='description'], form[action='/tarefas'] textarea[name='description']", "Subir testes no GitHub");
        page.locator("form[action='/tarefas'] button[type='submit']").click();

        String conteudo = page.content();
        assertTrue(conteudo.contains("Tarefa cadastrada com sucesso."));
        assertTrue(conteudo.contains("Entregar atividade de LES"));
        assertTrue(conteudo.contains("Subir testes no GitHub"));
    }

    @Test
    void deveAlternarPrioridadeDaTarefaPelaInterface() {
        Task tarefa = taskService.create("Revisar arquitetura", "Verificar camadas");

        page.navigate(getBaseUrl() + "/tarefas");
        page.locator("form[action='/tarefas/" + tarefa.getId() + "/prioridade'] button").click();

        assertTrue(page.content().contains("Prioridade atualizada."));
        Task atualizada = taskRepository.findById(tarefa.getId()).orElseThrow();
        assertTrue(atualizada.isPriority());
    }

    @Test
    void deveFinalizarTarefaEVisualizarNaTelaDeFinalizadas() {
        Task tarefa = taskService.create("Escrever testes E2E", "Usar Playwright");

        page.navigate(getBaseUrl() + "/tarefas");
        page.locator("form[action='/tarefas/" + tarefa.getId() + "/finalizar'] button").click();

        assertTrue(page.content().contains("Tarefa finalizada."));
        assertFalse(page.content().contains("Escrever testes E2E"));

        page.navigate(getBaseUrl() + "/tarefas/finalizadas");
        assertTrue(page.content().contains("Tarefas finalizadas"));
        assertTrue(page.content().contains("Escrever testes E2E"));
    }

    @Test
    void deveCancelarTarefaEPesquisarPorStatusETexto() {
        Task ativa = taskService.create("Manter tarefa ativa", "Detalhes importantes");
        Task paraCancelar = taskService.create("Tarefa descartada", "Não será feita");

        page.navigate(getBaseUrl() + "/tarefas");
        page.locator("form[action='/tarefas/" + paraCancelar.getId() + "/cancelar'] button").click();

        assertTrue(page.content().contains("Tarefa cancelada."));
        assertEquals(TaskStatus.CANCELLED, taskRepository.findById(paraCancelar.getId()).orElseThrow().getStatus());

        page.navigate(getBaseUrl() + "/tarefas/pesquisar?text=descartada&status=CANCELLED");
        String resultado = page.content();
        assertTrue(resultado.contains("Resultado da pesquisa"));
        assertTrue(resultado.contains("Tarefa descartada"));
        assertFalse(resultado.contains(ativa.getTitle()));
    }
}