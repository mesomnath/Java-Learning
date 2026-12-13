package javaBasics.forLoops;

public class ForLoopExtra {
    public static void main (String args[]){
        _diffInitializeSection();
        _omittedSection();

    }

    public static void  _diffInitializeSection(){
        int n, m;
        for (n=1, m= 50; n<m; n=n+1, m=m-1){ // we can write multiple part using "," comma seperated section.
            System.out.println(n + "  " + m);
            System.out.println("------");
        }
    }

    public static void _omittedSection(){
        int m = 5;
        for(;m != 100;){ //one or more section can be omitted
            System.out.println("before increment " + m);
            System.out.println(m);
            m = m+5;
            System.out.println("after increment " + m);
        }
    }


}
