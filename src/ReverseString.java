public class ReverseString {
    public static String reverseLettersOnly(String s) {
        char[] characters = s.toCharArray();
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Move left pointer if it's a digit
            if (Character.isDigit(characters[left])) {
                left++;
//                System.out.println(left);
            }
            // Move right pointer if it's a digit
            else if (Character.isDigit(characters[right])) {
                right--;
//                System.out.println(right);

            }
            // Both are letters, so swap them
            else {
                char temp = characters[left];
                characters[left] = characters[right];
                characters[right] = temp;
                left++;
                right--;
                System.out.println(temp);

            }
        }
        return new String(characters);
    }

    public static void main (String[] args){
        String value = "Aut4oma6tion";
        String returnedValue = reverseLettersOnly(value);
        System.out.println(returnedValue);

    }
}
