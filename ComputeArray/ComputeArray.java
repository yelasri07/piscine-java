public class ComputeArray {
    public static int[] computeArray(int[] array) {
        if (array == null) {
            return new int[0];
        }

        for (int i = 0; i < array.length; i++) {
            int current_value = array[i];
            if (current_value % 3 == 0) {
                array[i] = current_value * 5;
                continue;
            }

            for (int j = 1; j <= current_value; j += 3) {
                if (j == current_value)
                    array[i] = current_value + 7;
            }
        }

        return array;
    }
}