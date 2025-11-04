public class ExerciseRunner {
    public static void main(String[] args) {
        int[] array = ComputeArray.computeArray(null);
        for (int i : array) {
            System.out.print(i + " ");
        }
    }
}