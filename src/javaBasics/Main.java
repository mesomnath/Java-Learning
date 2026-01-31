package javaBasics;

/*
 static keyword allows to call the main method without creating an object of a class.
 When a method declares a static, it does not require to create object seperately, it directly associated with same class

 for non-static keyword, it requires to create an object first to define the instance of that class.


 */

class MyClass {
    public static void myStaticMethod() {
        System.out.println("Static method called");
    }

    public void myNonStaticMethod() {
        System.out.println("Non-static method called");
    }
}

public class Main {
    public static void main(String[] args) {
        // Calling the static method
        MyClass.myStaticMethod(); // No object needed

        // Calling the non-static method requires an object
        MyClass obj = new MyClass();
        obj.myNonStaticMethod();
    }
}