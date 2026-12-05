
public class second {
    public static void main(String[] args) {

        int numbers[] = {10, 20, 30, 40, 50};

        // Print all array elements
        System.out.println("Array Elements:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        // Calculate sum of array elements
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        System.out.println("\nSum = " + sum);

        // Calculate average
        double average = (double) sum / numbers.length;
        System.out.println("Average = " + average);

        // Find largest element
        int largest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Largest Element = " + largest);
    }
}
