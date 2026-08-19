public class NumberProcessor {

    public static int calculate(int[] numbers) {
        int result = 0;

        for (int number : numbers) {
            if (number > 0) {
                result += number;
            } else {
                result -= number;
            }
        }

        return result;
    }
}