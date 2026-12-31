/**
 * @author jawc
 */
package jawc.taskmanager.application;

import jawc.taskmanager.application.output.TaskOutput;
import jawc.taskmanager.domain.TaskId;
import jawc.taskmanager.domain.TaskNotFoundException;
import jawc.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class GetTaskByIdUseCase {

    private final TaskRepository repository;

    public GetTaskByIdUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(TaskId id){
        return repository.findById(id).map(TaskOutput::from).orElseThrow(new TaskNotFoundException);
    }
}
