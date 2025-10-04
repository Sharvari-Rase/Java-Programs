//7)Find the Number of Occurrences of a Given Number

import java.util.Scanner;

public class CountOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter number to count: ");
        int x = sc.nextInt();
        int count = 0;
        for (int i = 0; i < n; i++)
            if (arr[i] == x) count++;

        System.out.println("Occurrences of " + x + ": " + count);
    }
}

