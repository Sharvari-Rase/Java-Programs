//swap no.

public class SwapExample {
    public static void main(String[] args) {
        int a = 5, b = 10;

        // Swapping with temp variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
