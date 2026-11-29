public class first {
    public static void main(String[] args){
        Student s1 = new Student("bhuupendra");
        System.out.println(s1.name);
    }
}

class Student {
    String name;
    int roll;

    Student(String name){
        this.name = name;
    }
}

/* 
    Constructors

    Constructor is a special method which is invoked automatically at the 
    time of object creation.
    
    -Constructors have the same name as class or structure.
    -Constructores dont't have a return type. (Not even void)
    -Constructores are only called once, at object creation.
    -Memory allocation happens when constructor is called.
*/
