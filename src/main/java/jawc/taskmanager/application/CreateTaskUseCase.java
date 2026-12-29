/**
 * @author jawc
 */
package jawc.taskmanager.application;

import jawc.taskmanager.application.input.CreateTaskInput;
import jawc.taskmanager.domain.Task;

public class CreateTaskUseCase {
    void execute(CreateTaskInput input) {
        var task = new Task(input.title(), input.description());
        /// repository
    }
}
