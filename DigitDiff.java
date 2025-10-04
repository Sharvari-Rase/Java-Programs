//5) Difference Between Largest and Smallest Digit

import java.util.*;
public class DigitDiff {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int max=0,min=9;
        while(num>0){
            int d = num%10;
            if(d>max) max=d;
            if(d<min) min=d;
            num/=10;
        }
        System.out.println("Difference: "+(max-min));
    }
}