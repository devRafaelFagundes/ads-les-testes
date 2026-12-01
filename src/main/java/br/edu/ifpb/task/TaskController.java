package br.edu.ifpb.task;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/tarefas";
    }

    @GetMapping("/tarefas")
    public String list(Model model) {
        model.addAttribute("tasks", service.listActive());
        model.addAttribute("viewTitle", "Tarefas atuais");
        model.addAttribute("searchStatus", "");
        model.addAttribute("searchText", "");
        return "tasks";
    }

    @GetMapping("/tarefas/finalizadas")
    public String completed(Model model) {
        model.addAttribute("tasks", service.listCompleted());
        model.addAttribute("viewTitle", "Tarefas finalizadas");
        model.addAttribute("searchStatus", "COMPLETED");
        model.addAttribute("searchText", "");
        return "tasks";
    }

    @PostMapping("/tarefas")
    public String create(@RequestParam String title,
                         @RequestParam(required = false, defaultValue = "") String description,
                         RedirectAttributes redirectAttributes) {
        try {
            service.create(title, description);
            redirectAttributes.addFlashAttribute("success", "Tarefa cadastrada com sucesso.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/tarefas";
    }

    @PostMapping("/tarefas/{id}/prioridade")
    public String togglePriority(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.togglePriority(id);
            redirectAttributes.addFlashAttribute("success", "Prioridade atualizada.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/tarefas";
    }

    @PostMapping("/tarefas/{id}/finalizar")
    public String complete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.complete(id);
            redirectAttributes.addFlashAttribute("success", "Tarefa finalizada.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/tarefas";
    }

    @PostMapping("/tarefas/{id}/cancelar")
    public String cancel(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.cancel(id);
            redirectAttributes.addFlashAttribute("success", "Tarefa cancelada.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/tarefas";
    }

    @GetMapping("/tarefas/pesquisar")
    public String search(@RequestParam(required = false, defaultValue = "") String text,
                         @RequestParam(required = false) String status,
                         Model model) {
        TaskStatus selectedStatus = null;
        if (status != null && !status.isBlank()) {
            try {
                selectedStatus = TaskStatus.valueOf(status);
            } catch (IllegalArgumentException ignored) {
                selectedStatus = null;
            }
        }

        model.addAttribute("tasks", service.search(text, selectedStatus));
        model.addAttribute("viewTitle", "Resultado da pesquisa");
        model.addAttribute("searchText", text);
        model.addAttribute("searchStatus", status == null ? "" : status);
        return "tasks";
    }
}
