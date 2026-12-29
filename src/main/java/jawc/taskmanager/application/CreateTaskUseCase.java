/**
 * @author jawc
 */
package jawc.taskmanager.application;

import jawc.taskmanager.application.input.CreateTaskInput;
import jawc.taskmanager.application.output.TaskOutput;
import jawc.taskmanager.domain.Task;
import jawc.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {
    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(CreateTaskInput input) {
        var task = new Task(input.title(), input.description());
        /// repository
        var saved = repository.save(task);

        return TaskOutput.from(saved);
    }
}
