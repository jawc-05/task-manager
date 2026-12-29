/**
 * @author jawc
 */
package jawc.taskmanager.application;

import jawc.taskmanager.application.input.CreateTaskInput;
import jawc.taskmanager.application.output.TaskOutput;
import jawc.taskmanager.domain.Task;

public class CreateTaskUseCase {
    TaskOutput execute(CreateTaskInput input) {
        var task = new Task(input.title(), input.description());
        /// repository

        return TaskOutput.from(task);
    }
}
