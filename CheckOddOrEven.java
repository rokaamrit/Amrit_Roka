import java.util.Scanner;
public class CheckOddOrEven {
     public static boolean  check(int a){
        if(a%2==0){
            return true;
        }
        else{
            return false;
        }
    }
        

        public static void main (String[]args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number:");
            int   num = sc.nextInt();

            if( check (num)){
                System.out.println( num + " is even.");
            }
            else{
                System.out.println( num + " is odd.");
            }

            sc.close();
    }
}
