
public class first {

    // Encapsulation:
    // Variables ko private banakar data ko hide karna.

    private String name;
    private int age;

    // Setter method:
    // Name ki value set karne ke liye.
    public void setName(String name) {
        this.name = name;
    }

    // Getter method:
    // Name ki value access karne ke liye.
    public String getName() {
        return name;
    }

    // Setter method:
    // Age ki value set karne ke liye.
    public void setAge(int age) {
        this.age = age;
    }

    // Getter method:
    // Age ki value access karne ke liye.
    public int getAge() {
        return age;
    }

    public static void main(String[] args) {

        // Object create kiya.
        first s1 = new first();

        // Setter methods se data set kiya.
        s1.setName("Bhupendra");
        s1.setAge(23);

        // Getter methods se data access kiya.
        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
    }
}
