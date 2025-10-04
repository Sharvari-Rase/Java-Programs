// 3) Print Duplicate Digit in a Number

import java.util.*;
public class DuplicateDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        String num = sc.next();
        Set<Character> seen = new HashSet<>();
        Set<Character> dup = new HashSet<>();
        for(char c: num.toCharArray()){
            if(!seen.add(c)) dup.add(c);
        }
        System.out.println("Duplicate digits: "+dup);
    }
}