import java.util.Scanner;

public class Loop_Q4 {
    public static void main(String[] args) {
        //Write a program to print the Fibonacci series up to n terms.
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number of terms in the Fibonacci series :");
        int n = sc.nextInt();

        int a = 0, b = 1;

        System.out.println("Fibonacci series up to " + n + "terms :");
        if (n >= 1) {
            System.out.print(a + " ");
         }
         if (n >= 2) {
            System.out.print(b + " ");


         for (int i = 3; i <= n; i++) {
            int c = a + b;      // next number is sum of previous two
            System.out.print(c + " ");
            a = b;              // update a and b for next iteration
            b = c;
        }

        sc.close();
    }


    }
    
}
