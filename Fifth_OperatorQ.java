import java.util.Scanner;
public class Fifth_OperatorQ {
    public static void main(String[] args) {
       // Write a program using logical AND (&&) and OR (||) to check if a number lies between 10 and 100.
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number:");
       int num = sc.nextInt();

       if( num>=10 && num<=100){
        System.out.println( num + "  is lie between 10 and 100");
       } 
       else {
        System.out.println(num + "  is not lie between 10 and 100.");
       }

       if (num<10 || num>100){
        System.out.println(num + " is  not lie between 10 and 100.");
       }
       else {
        System.out.println(num + " is  lie between 10 and 100.");
       }
       sc.close();
    }
}