package br.edu.ifpb.task;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    // RF-01: Cadastro de nova tarefa

    @Test
    void deveCadastrarTarefa() {
        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Task task = service.create("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");
        assertEquals("Trabalhar no projeto da CLAI", task.getTitle());
        assertEquals("Implementar cadastro de alunos", task.getDescription());
        assertEquals(TaskStatus.ACTIVE, task.getStatus());
        assertFalse(task.isPriority());

        verify(repository).save(any(Task.class));
    }

    @Test
    void deveCadastrarTarefaComDescricaoNula() {
        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Task task = service.create("Trabalhar no projeto da CLAI", null);
        assertEquals("", task.getDescription());
        verify(repository).save(any(Task.class));
    }

    @Test
    void naoDeveriaCadastrarTarefaComTituloNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> service.create(null, "Implementar cadastro de alunos"));

        verify(repository, never()).save(any(Task.class));
    }

    @Test
    void naoDeveriaCadastrarTarefaComTituloVazio() {
        assertThrows(IllegalArgumentException.class,
                () -> service.create("   ", "Descrição"));

        verify(repository, never()).save(any(Task.class));
    }

    // RF-02: Assinalar tarefa com prioridade

    @Test
    void deveriaMarcarPrioridadeDaTarefa() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");

        when(repository.findById(1L)).thenReturn(Optional.of(task));
        service.togglePriority(1L);
        assertTrue(task.isPriority());
        verify(repository).save(task);
    }

    @Test
    void deveRemoverPrioridadeDaTarefa() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");
        task.setPriority(true);

        when(repository.findById(1L)).thenReturn(Optional.of(task));
        service.togglePriority(1L);
        assertFalse(task.isPriority());
        verify(repository).save(task);
    }

    @Test
    void naoDeveAlterarPrioridadeDeTarefaFinalizada() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");
        task.setStatus(TaskStatus.COMPLETED);

        when(repository.findById(1L)).thenReturn(Optional.of(task));
        assertThrows(IllegalArgumentException.class,
                () -> service.togglePriority(1L));
        verify(repository, never()).save(any(Task.class));
    }

    // RF-03: Cancelamento de tarefas

    @Test
    void deveCancelarTarefaAtiva() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");

        when(repository.findById(1L)).thenReturn(Optional.of(task));
        service.cancel(1L);
        assertEquals(TaskStatus.CANCELLED, task.getStatus());
        verify(repository).save(task);
    }

    @Test
    void naoDeveCancelarTarefaInexistente() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.cancel(1L));

        verify(repository, never()).save(any(Task.class));
    }

    @Test
    void naoDeveCancelarTarefaFinalizada() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");
        task.setStatus(TaskStatus.COMPLETED);
        when(repository.findById(1L)).thenReturn(Optional.of(task));
        assertThrows(IllegalArgumentException.class,
                () -> service.cancel(1L));

        verify(repository, never()).save(any(Task.class));
    }

    // RF-04: Finalizar tarefas

    @Test
    void deveFinalizarTarefaAtiva() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");

        when(repository.findById(1L)).thenReturn(Optional.of(task));
        service.complete(1L);
        assertEquals(TaskStatus.COMPLETED, task.getStatus());
        verify(repository).save(task);
    }

    @Test
    void naoDeveFinalizarTarefaInexistente() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.complete(1L));
        verify(repository, never()).save(any(Task.class));
    }

    // RF-05: Listar tarefas existentes

    @Test
    void deveListarTarefasAtivas() {
        List<Task> tasks = List.of(
                new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos"),
                new Task("Terminar projeto de banco de dados", "Implementar conexão com firebase")
        );

        when(repository.findByStatusOrderByPriorityDescCreatedAtDesc(
                TaskStatus.ACTIVE)).thenReturn(tasks);
        List<Task> result = service.listActive();
        assertEquals(2, result.size());
        assertEquals(tasks, result);
        verify(repository).findByStatusOrderByPriorityDescCreatedAtDesc(
                TaskStatus.ACTIVE);
    }

    @Test
    void deveRetornarVazioQuandoNaoExistiremTarefasAtivas() {
        when(repository.findByStatusOrderByPriorityDescCreatedAtDesc(
                TaskStatus.ACTIVE)).thenReturn(List.of());

        List<Task> result = service.listActive();
        assertTrue(result.isEmpty());
    }

    // RF-06: Listar as tarefas finalizadas

    @Test
    void deveListarTarefasFinalizadas() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");
        task.setStatus(TaskStatus.COMPLETED);

        when(repository.findByStatusOrderByPriorityDescCreatedAtDesc(
                TaskStatus.COMPLETED)).thenReturn(List.of(task));
        List<Task> result = service.listCompleted();
        assertEquals(1, result.size());
        assertEquals(TaskStatus.COMPLETED, result.get(0).getStatus());
        verify(repository).findByStatusOrderByPriorityDescCreatedAtDesc(
                TaskStatus.COMPLETED);
    }

    @Test
    void deveRetornarVazioQuandoNaoExistiremTarefasFinalizadas() {
        when(repository.findByStatusOrderByPriorityDescCreatedAtDesc(
                TaskStatus.COMPLETED)).thenReturn(List.of());

        List<Task> result = service.listCompleted();

        assertTrue(result.isEmpty());
    }

    // RF-07: Pesquisar tarefas

    @Test
    void devePesquisarTarefasPorTextoEStatus() {
        Task task = new Task("Trabalhar no projeto da CLAI", "Implementar cadastro de alunos");

        when(repository.search("CLAI", TaskStatus.ACTIVE))
                .thenReturn(List.of(task));

        List<Task> result = service.search("CLAI", TaskStatus.ACTIVE);
        assertEquals(1, result.size());
        assertEquals("Trabalhar no projeto da CLAI", result.get(0).getTitle());
        verify(repository).search("CLAI", TaskStatus.ACTIVE);
    }

    @Test
    void devePesquisarSemFiltro() {
        when(repository.search("CLAI", null))
                .thenReturn(List.of(new Task("Trabalhar no projeto da CLAI", "")));

        List<Task> result = service.search("CLAI", null);
        assertEquals(1, result.size());
        verify(repository).search("CLAI", null);
    }

    @Test
    void deveRetornarVazioQuandoNaoEncontrarTarefas() {
        when(repository.search("Inexistente", null))
                .thenReturn(List.of());

        List<Task> result = service.search("Inexistente", null);
        assertTrue(result.isEmpty());
    }
}
