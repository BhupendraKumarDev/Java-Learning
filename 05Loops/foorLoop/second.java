
public class second {
    public static void main(String[] args) {

        // Print numbers from 1 to 10
        System.out.println("Numbers from 1 to 10:");

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // Print even numbers from 1 to 20
        System.out.println("\nEven Numbers from 1 to 20:");

        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }

        // Print multiplication table of 5
        System.out.println("\nTable of 5:");

        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }
    }
}
