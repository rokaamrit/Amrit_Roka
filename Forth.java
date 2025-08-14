public class Forth {
    public static void main(String[] args) {
        int a=5 , b=6;
        //Prefix (++a): Increments first, then uses the new value.
        // Postfix (a++): Uses the current value, then increments.

        int sum= ++a + ++a + a++;
       //sum = 6 (a=6) + 7 (a=7) + 7 (a=8)
       int subtract = --b + --b + b--;
       // subtract = 5(b=5) + 4(b=4) + 4(b=3)
        System.out.println(sum);
        System.out.println(subtract);
    }
}
