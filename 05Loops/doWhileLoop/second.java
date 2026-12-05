
public class second {
    public static void main(String[] args) {

        // Print numbers from 1 to 10
        System.out.println("Numbers from 1 to 10:");

        int i = 1;
        do {
            System.out.println(i);
            i++;
        } while (i <= 10);

        // Print even numbers from 2 to 20
        System.out.println("\nEven Numbers from 2 to 20:");

        int num = 2;
        do {
            System.out.println(num);
            num += 2;
        } while (num <= 20);

        // Print multiplication table of 7
        System.out.println("\nTable of 7:");

        int j = 1;
        do {
            System.out.println("7 x " + j + " = " + (7 * j));
            j++;
        } while (j <= 10);
    }
}
