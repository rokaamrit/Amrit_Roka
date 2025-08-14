import java.util.Scanner;

public class ReadUntilExit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter lines (type 'exit' anywhere in line to stop):");

        while (true) {
            String line = sc.nextLine();
            if (line.toLowerCase().contains("exit")) {
                break;
            }
            System.out.println("You typed: " + line);
        }

        sc.close();
    }
}
