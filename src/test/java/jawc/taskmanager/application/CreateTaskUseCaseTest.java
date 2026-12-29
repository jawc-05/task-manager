package jawc.taskmanager.application;


import jawc.taskmanager.application.input.CreateTaskInput;
import jawc.taskmanager.application.output.TaskOutput;
import jawc.taskmanager.domain.Task;
import jawc.taskmanager.domain.TaskRepository;
import jawc.taskmanager.infraestructure.repository.InMemoryTaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest {
    @Mock
    TaskRepository repository;

    @InjectMocks
    CreateTaskUseCase useCase;

    // @BeforeEach
    // void setUp() {
    //     this.useCase= new CreateTaskUseCase(new InMemoryTaskRepository());
    // }

    @Test
    void should_create_task_sucessfully() {
        //given
        var input = new CreateTaskInput("Estudar Java", Optional.of("Finalizar o módulo de Records"));

        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        //when
        TaskOutput output = this.useCase.execute(input);

        //then
        assertNotNull(output);
        assertNotNull(output.id());
        assertEquals("Estudar Java", output.title());
        assertEquals(Optional.of("Finalizar o módulo de Records"),  output.description());


        verify(repository, times(1)).save(any(Task.class));
    }

}