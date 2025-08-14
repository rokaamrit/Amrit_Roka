public class Third {
    public static void main (String []args){
        int a=3;
        int b=6;
        System.out.println("Before Swapping:");
        System.out.println("a=" + a +  ", b= " +b);
        // Swapping two number using Arthmetic opration
        // a=a+b;
        // b=a-b;
        // a=a-b; 

        // Swapping two number using XOR operation.
            // a=a^b;
            // b=a^b;
            // a=a^b;

        

        // Swapping using temporary variable or temp.

             int temp=a;
             a=b;
             b=temp;
        System.out.println("After Swapping:");
        System.out.println("a=" +a + ", b = "+ b);
        
    }
    
}
