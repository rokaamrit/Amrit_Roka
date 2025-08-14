import java.util.Scanner;
public class Loop_Q2 {
    public static void main(String[] args) {
        // Write a program to print the multiplication table of a number.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to print its multiplication table:");
        int a = sc.nextInt();

        System.out.println("The multiplication table of " + a + " is :");
        

        for(int i=0; i<=10 ; i++){
            
            System.out.println(a+ " X "  + i +  " = " + (a*i));
        }
        sc.close();
    }
}
