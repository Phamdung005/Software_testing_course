import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberProcessorTest {

    @Test
    void shouldProcessPositiveAndNegativeNumbers() {
        int[] numbers = {1, -2, 3, -4};

        int result = NumberProcessor.calculate(numbers);

        assertEquals(10, result);
    }
    @Test
    void shouldHandleOnlyPositiveNumbers() {
        int[] numbers = {1, 2, 3};

        assertEquals(6, NumberProcessor.calculate(numbers));
    }

    @Test
    void shouldHandleOnlyNegativeNumbers() {
        int[] numbers = {-1, -2, -3};

        assertEquals(6, NumberProcessor.calculate(numbers));
    }

    @Test
    void shouldHandleEmptyArray() {
        int[] numbers = {};

        assertEquals(0, NumberProcessor.calculate(numbers));
    }
}