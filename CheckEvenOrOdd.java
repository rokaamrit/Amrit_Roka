 import java.util.Scanner;
 public class CheckEvenOrOdd { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
                System.out.println("Enter the number :");
                int num =  sc.nextInt();

        if(num == 0 ){
        System.out.println("The number is zero  (even).");
        }
        else if (num%2 == 0){
         System.out.println("the number is even.");
        }

        else {
        System.out.println("The given number is odd.");
        }
        sc.close();
    }
}
