// https://leetcode.com/problems/count-items-matching-a-rule/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CountItemsMatchingARule {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows in the list :- ");
        int rows = sc.nextInt();
        System.out.print("Enter the number of columns in the list :- ");
        int cols = sc.nextInt();
        List<List<String>> list = new ArrayList<>();
        for(int i = 0; i < rows; i++){
            list.add(new ArrayList<>());
            System.out.print("Enter " + cols + " number of strings :- ");
            for(int j = 0; j < cols; j++){
                list.get(i).add(sc.next());
            }
        }
        System.out.print("Enter the rule key :- ");
        String ruleKey = sc.next();
        System.out.print("Enter the rule value :- ");
        String ruleValue = sc.next();
        System.out.println("Result: " + countMatches(list, ruleKey, ruleValue));
        sc.close();
    }

    public static int countMatches(List<List<String>> items, String ruleKey, String ruleValue){
        int count = 0;
        int rk;
        if(ruleKey.equals("type")){
            rk = 0;
        }
        else if(ruleKey.equals("color")){
            rk = 1;
        }
        else{
            rk = 2;
        }
        for (List<String> item : items) {
            if (item.get(rk).equals(ruleValue)) {
                count++;
            }
        }
        return count;
    }
}
