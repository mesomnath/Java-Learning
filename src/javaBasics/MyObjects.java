package javaBasics;
/*
Object and class accessibility:
Class : it is a blueprint or a template to create an object which consists of a variables and attributes along with methods
        class is a logical construct, and it does not occupy any memory space
Object: object is a specified instance of a class, it follows what class has already defined blueprint/ template.
        object consists of a physical entity and it occupies the memory spaces.
 */

class Dog{
    // variables or attributes
    String name;
    String breed;
    String color;

    //methods
    void bark( String name){
        System.out.println(name + " barks Woof!");
    }
}

public class MyObjects {

    public  static  void main(String[] args){
        // calling class to create objects
        Dog max = new Dog();
        max.breed ="German Shepard";
        max.color = "Black tan";
        max.name = "Max";

        // creating another object
        Dog newMark = new Dog();
        newMark.breed = "Golden Retreiver";
        newMark.name = "New Mark";
        newMark.color= "Golden";

        // output
        System.out.println(max.breed + "'s name is " + max.name + " and color is "+ max.color);
        max.bark(max.name);
        System.out.print("My shopping List:\n\tBread\n\t\"Organic\"Mik\n\tApples\\Pears");
        //dog2
        System.out.println(newMark.breed + "'s name is " + newMark.name + " and color is "+ newMark.color);
        newMark.bark(newMark.name);
        int a=10, b=20, c = 30;
        System.out.println(a + b +c);


    }

}
