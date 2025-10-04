//WAP Replace Digit

import java.util.Scanner;
public class ReplaceDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        String num = sc.next();
        System.out.print("Enter digit to replace: ");
        char oldD = sc.next().charAt(0);
        System.out.print("Enter new digit: ");
        char newD = sc.next().charAt(0);
        System.out.println("Result: "+num.replace(oldD,newD));
    }
}