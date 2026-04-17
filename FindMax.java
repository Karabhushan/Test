public class FindMax {
    public static void main(String[] args) {
        int[] numbers = {3, 5, 7, 2, 8}; // You can change this array to test with different values
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("The maximum number in the array is: " + max);
    }
}