import java.util.Scanner;

public class ClassGrades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("how many students are in our class");
        int students = scanner.nextInt();
        // Double studentGrade = scanner.nextDouble();
        
        double studentGrades[] = new double[students];
        String studentNames[] = new String[students];

        for (int i =0; i < studentGrades.length ; i++) {
        System.out.println("give me the grades");
        studentGrades[i] = scanner.nextDouble();
        System.out.println("name please");
        studentNames[i] = scanner.next();
        }
 
        Double Average = 0.0;
        
        for (int i =0; i < students; i++) {Average += studentGrades[i];}

        

        System.out.println("The average grade is " + (Average)/students);}
        
        }
    

