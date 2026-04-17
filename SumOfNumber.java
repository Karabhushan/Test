public class SumOfNumber {
    public static void main(String[] args) {
        int number = 5; // You can change this number to test with different values
        int sum = 0;

        for (int i = 1; i <= number; i++) {
            sum += i;
        }

        System.out.println("The sum of numbers from 1 to " + number + " is: " + sum);
    }
}