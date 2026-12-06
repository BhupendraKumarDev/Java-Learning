public class first {
    public static void main(String[] args){
         DestructorExample obj = new DestructorExample();

        obj = null; // Object is now eligible for GC

        System.gc(); // Request garbage collection
    }

    // finalize() method (Deprecated)
    protected void finalize() {
        System.out.println("Object destroyed");
    }
}


/* 

        Destructor in Java
A Destructor is used to destroy an object and release its resources when they are no longer needed.
- In C++, destructors are supported.
- Java does not have an explicit destructor.
- Java uses Garbage Collector (GC) to automatically remove unused objects from memory.

Explanation:
1. obj creates an object.
2. obj = null removes its reference.
3. System.gc() requests garbage collection.
4. GC may remove the unused object.
Note: Java does not guarantee when garbage collection will happen. finalize() is deprecated and should not be used in modern Java.
*/
