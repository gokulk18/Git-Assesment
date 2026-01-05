import java.util.*;

class Solution {

    public static String reverseOnlyDigits(String s) {

        // ✍️ WRITE YOUR LOGIC HERE ONLY
        StringBuilder digits=new StringBuilder();
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                digits.append(ch);
            }
        }
        digits.reverse();

        StringBuilder result=new StringBuilder();
        int digitindex=0;

        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                result.append(digits.charAt(digitindex));
                digitindex++;
            }
            else{
                result.append(ch);
            }
        }
return result.toString();

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample input
        String s = sc.nextLine();   // example: a1b2c3

        System.out.println(reverseOnlyDigits(s));
    }
}
