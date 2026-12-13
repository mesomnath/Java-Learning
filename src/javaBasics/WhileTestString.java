package javaBasics;


public class WhileTestString {
    public static void main(String args[]){
        StringBuffer string = new StringBuffer();
        char c;
        System.out.println("Enter a String");
        try{
            while ((c = (char)System.in.read()) != '\n'){
                System.out.println(c);
                string.append(c);
                System.out.println(string);
            }
        } catch (Exception e) {
            System.out.println("Error in input");
        }
        System.out.println("You have entered: " + string);
    }
}
