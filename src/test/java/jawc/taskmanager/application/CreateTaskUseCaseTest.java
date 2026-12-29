package jawc.taskmanager.application;


import jawc.taskmanager.application.input.CreateTaskInput;
import jawc.taskmanager.application.output.TaskOutput;
import jawc.taskmanager.infraestructure.repository.InMemoryTaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CreateTaskUseCaseTest {
    CreateTaskUseCase useCase;

    @BeforeEach
    void setUp() {
        this.useCase= new CreateTaskUseCase(new InMemoryTaskRepository());
    }

    @Test
    void should_create_task_sucessfully() {
        //given
        var input = new CreateTaskInput("Estudar Java", Optional.of("Finalizar o módulo de Records"));

        //when
        TaskOutput output = this.useCase.execute(input);

        //then
        assertNotNull(output);
        assertNotNull(output.id());
        assertEquals("Estudar Java", output.title());
        assertEquals(Optional.of("Finalizar o módulo de Records"),  output.description());

    }

}