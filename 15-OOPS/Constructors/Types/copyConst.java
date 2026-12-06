
public class copyConst {

    int id;
    String name;

    // Parameterized constructor
    copyConst(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Copy Constructor
    copyConst(copyConst obj) {
        this.id = obj.id;       // Copy id from existing object
        this.name = obj.name;   // Copy name from existing object
    }

    public static void main(String[] args) {

        // Creating first object
        copyConst obj1 = new copyConst(101, "Bhupendra");

        // Creating second object using copy constructor
        copyConst obj2 = new copyConst(obj1);

        // Printing first object data
        System.out.println("First Object:");
        System.out.println(obj1.id);
        System.out.println(obj1.name);

        // Printing copied object data
        System.out.println("Second Object:");
        System.out.println(obj2.id);
        System.out.println(obj2.name);
    }
}



/* 
    Short Explanation
1. obj1 – First object create karta hai aur usme data store karta hai.
2. copyConst(copyConst obj) – Ye copy constructor hai, jo existing object ko parameter ke form mein leta hai.
3. this.id = obj.id – Existing object ki ID copy karta hai.
4. this.name = obj.name – Existing object ka name copy karta hai.
5. obj2 – obj1 ka data copy karke new object create karta hai.

*/