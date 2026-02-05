public class PalindromCheckerString {

    static String reversedString(String value){
        String returnedValue = "";

        int counter = value.trim().toLowerCase().length();
        for(int i = counter-1; i >= 0; i--){
            returnedValue = returnedValue + value.charAt(i);
        }
        return  returnedValue;
    }


    public static void main(String[] args){
        String given = "Madam is a , a ,si Madam";
        String reversedValue = reversedString(given);
        if(given.equalsIgnoreCase(reversedValue)){
            System.out.println("Its palindroms");
        }else{
            System.out.println("Its not a palindroms");
        }
    }
}
