// https://leetcode.com/problems/check-if-the-sentence-is-pangram/description/

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CheckIfTheSentenceIsPangram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string :- ");
        String str = sc.next();
        if(checkIfPangram(str)){
            System.out.println("Result: True");
        }
        else{
            System.out.println("Result: False");
        }
        sc.close();
    }

    public static boolean checkIfPangram(String str){
        Set<Character> set = new HashSet<>();
        for(char ch : str.toCharArray()){
            set.add(ch);
        }
        return set.size() == 26;
    }
}
