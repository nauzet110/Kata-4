package software.ulpgc.katas.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.domain.InvalidInputException;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.infrastructure.adapters.GsonSeriesSerializer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculateFibonacciSeriesUseCaseTest {
    private final CalculateFibonacciSeriesUseCase useCase = new CalculateFibonacciSeriesUseCase(new GsonSeriesSerializer());

    @Test
    void calculates_fibonacci_series_for_valid_length(){
        Output output = useCase.execute(inputOf(7));
        assertEquals("{\"values\":[0,1,1,2,3,5,8]}", output.result());
    }
    @Test
    void returns_empty_series_for_zero(){
        Output output = useCase.execute(inputOf(0));
        assertEquals("{\"values\":[]}", output.result());
    }
    @Test
    void rejects_negative_length(){
        assertThrows(InvalidInputException.class, () -> useCase.execute(inputOf(-1)));
    }
    @Test
    void rejects_length_above_limit(){
        assertThrows(InvalidInputException.class, () -> useCase.execute(inputOf(48)));
    }

    private Input inputOf(int value) {
        return name -> new Input.Parameter() {
            @Override
            public String asString() {
                return String.valueOf(value);
            }
            @Override
            public int asInteger() {
                return value;
            }
        };
    }
}
