package co.planificador.tareas.service;

import co.planificador.tareas.model.Task;
import co.planificador.tareas.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task create(Task data) {
        Task task = new Task();
        copyEditableFields(data, task);
        return taskRepository.save(task);
    }

    @Transactional
    public Task update(Long id, Task data) {
        Task task = findTaskForWrite(id);
        copyEditableFields(data, task);
        return taskRepository.save(task);
    }

    @Transactional
    public void delete(Long id) {
        Task task = findTaskForWrite(id);
        taskRepository.delete(task);
    }

    private Task findTaskForWrite(Long id) {
        return taskRepository.findTaskById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe una tarea con el ID " + id));
    }

    private void copyEditableFields(Task source, Task destination) {
        destination.setName(source.getName());
        destination.setDescription(source.getDescription());
        destination.setDueDate(source.getDueDate());
        destination.setHora(source.getHora());
        destination.setCategoria(source.getCategoria());
        destination.setPrioridad(source.getPrioridad());
        destination.setStatus(source.getStatus());
    }
}
