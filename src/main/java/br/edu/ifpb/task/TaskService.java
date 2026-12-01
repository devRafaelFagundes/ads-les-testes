package br.edu.ifpb.task;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task create(String title, String description) {
        String normalizedTitle = title == null ? "" : title.trim();
        if (normalizedTitle.isEmpty()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }

        Task task = new Task(normalizedTitle, description == null ? "" : description.trim());
        return repository.save(task);
    }

    public List<Task> listActive() {
        return repository.findByStatusOrderByPriorityDescCreatedAtDesc(TaskStatus.ACTIVE);
    }

    public List<Task> listCompleted() {
        return repository.findByStatusOrderByPriorityDescCreatedAtDesc(TaskStatus.COMPLETED);
    }

    public List<Task> search(String text, TaskStatus status) {
        return repository.search(text == null ? "" : text.trim(), status);
    }

    public void togglePriority(Long id) {
        Task task = findEditableTask(id);
        task.setPriority(!task.isPriority());
        repository.save(task);
    }

    public void complete(Long id) {
        Task task = findActiveTask(id);
        task.setStatus(TaskStatus.COMPLETED);
        repository.save(task);
    }

    public void cancel(Long id) {
        Task task = findActiveTask(id);
        task.setStatus(TaskStatus.CANCELLED);
        repository.save(task);
    }

    private Task findEditableTask(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada."));
        if (task.getStatus() != TaskStatus.ACTIVE) {
            throw new IllegalArgumentException("Somente tarefas ativas podem mudar de prioridade.");
        }
        return task;
    }

    private Task findActiveTask(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada."));
        if (task.getStatus() != TaskStatus.ACTIVE) {
            throw new IllegalArgumentException("Somente tarefas ativas podem ser alteradas.");
        }
        return task;
    }
}
