 
 import java.util.Scanner;
 public class Loop_Q3 {
    public static void main(String[] args) {
        //Write a program to find the factorial of a number.
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number to print factorial of it:");
        int a = sc.nextInt();

        int factorial = 1;
        
        for(int i = 1; i <=a; i++){
            factorial *=i;
            System.out.println("step " + i + ": factorial = " + factorial);
        }
            System.out.println(" Final factorial of " +  a  + " is   =  " + factorial +":" );
        sc.close();

    }
}
