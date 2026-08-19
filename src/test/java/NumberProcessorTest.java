import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberProcessorTest {

    @Test
    void shouldProcessPositiveAndNegativeNumbers() {
        int[] numbers = {1, -2, 3, -4};

        int result = NumberProcessor.calculate(numbers);

        assertEquals(10, result);
    }
}