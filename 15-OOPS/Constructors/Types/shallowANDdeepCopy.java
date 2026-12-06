public class shallowANDdeepCopy {

    int id;
    String name;

    // Constructor
    shallowANDdeepCopy(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public static void main(String[] args) {

        // Original object
        shallowANDdeepCopy obj1 = new shallowANDdeepCopy(101, "Rahul");

        // Shallow Copy (Reference copy)
        shallowANDdeepCopy obj2 = obj1;

        // Deep Copy (New object with copied data)
        shallowANDdeepCopy obj3 = new shallowANDdeepCopy(obj1.id, obj1.name);

        obj2.name = "Aman";

        System.out.println("Original: " + obj1.name);
        System.out.println("Shallow Copy: " + obj2.name);
        System.out.println("Deep Copy: " + obj3.name);
    }
}

/* 

    Short Explanation
1. Shallow Copy
- Object ka reference copy hota hai.
- Dono references same object ko point karte hain.
- Ek object mein change karne par dusre se bhi same updated data dikhta hai.
2. Deep Copy
- Ek new object create hota hai.
- Original object ka data copy hota hai.
- Ek object mein change karne par dusre par effect nahi padta.
Note: Is example mein shallow copy reference assignment se ki gayi hai. Technically, Java mein shallow copy ka matlab naya object bana kar uske fields copy karna bhi ho sakta hai; reference assignment ko simple aliasing kehte hain.

*/