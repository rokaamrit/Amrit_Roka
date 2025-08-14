import java.util.Scanner;
public class Poblem2 {
    public static void main(String[] args) {
        //2. Write a grading system using if-else or switch-case.
        Scanner sc = new Scanner ( System.in);
        System.out.println("Mark list of five subjects;");
        System.out.println(" Enter mark of math:");
        double math = sc.nextDouble();
        System.out.println("Enter mark of science:");
        double science = sc.nextDouble();
        System.out.println("Enter mark of omath:");
        double omath = sc.nextDouble();
        System.out.println("Enter mark of social:");
        double social = sc.nextDouble();
        System.out.println("Enter mark of health:");
        double health = sc.nextDouble();

        System.out.println("The marks of math is :" + math);
        System.out.println("The marks of science is :" + science);
        System.out.println("The marks of omath is :" + omath);
        System.out.println("The marks of social is :" + social);
        System.out.println("The marks of health is :" + health);


        double obtainMarks = (math + science + omath + social + health);
        System.out.println("The total obtain makrs is : " + obtainMarks);
        double totalMarks = 5 * 100;
        System.out.println("The possible or maximum marks can be obtain is : " + totalMarks);
        double totalPercentage = obtainMarks/totalMarks*100;
        System.out.println("The total percentage is :" + totalPercentage);

        if(totalPercentage> 90){
            System.out.println("A+");
        }
           else if(totalPercentage>80){
                System.out.println("A");
            }
            else if(totalPercentage>70){
                System.out.println("B+");
            }
                else if(totalPercentage>60){
                    System.out.println("B");
                }
                    else if(totalPercentage>50){
                        System.out.println("C+");
                    }
                        else if(totalPercentage>40){
                            System.out.println("C");
                        }
                            else{
                                System.out.println("The student fails.");
                            }

        sc.close();

    }
    
}
