
class PalindromChecker {
    static int reverseInteger(int n){
        int reversedValue = 0;
        while (n>0){
            reversedValue = (reversedValue * 10) + n % 10;
            n = n/10;
        }
        return  reversedValue;
    }


    public  static void main(String[] args){
        int givenValue = 1234321;
        int n = reverseInteger(givenValue);
        System.out.println("Reversed value: " + n);
        if(n == givenValue){
            System.out.println("Its palindrome");
        }
        else {
            System.out.println("Its not a palindrome");
        }
    }
}
