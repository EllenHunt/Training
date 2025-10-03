import java.util.Scanner;
public class HelloWorld {
    public static void main (String[] args) {
        System.out.println("hello world :)");
        Scanner scanner = new Scanner(System.in);

        // variables
        // type name = "Value"

        int a = 1;
        double b = 1.0;
        String hello = "world";
        boolean yes = true;

        String output = "hello world";

        System.out.println("what year is it????");
        int year = scanner.nextInt();
        System.out.println("it is the year " + year);

        System.out.println("What is the tempeture????");
        double tempF = scanner.nextDouble();
        System.out.println("the tempeture is " + tempF);
        System.out.println("What year were u born?????");
        int birthYear = scanner.nextInt();
        System.out.println("You are " + (year - birthYear) + "years old :D");

        System.out.println("How long have you been going to MHS?");
        int yearsinMHS = scanner.nextInt();
        System.out.println("Youve been at MHS since " + (year - yearsinMHS) + ", wow");

        // addition: +
        // subtraction: -
        // division: /
        //multiplication: *

        System.out.println("I am a calculator, give me your first number");
        int number1 = scanner.nextInt();
        System.out.println("ok,nowtype in the second number");
        int number2 = scanner.nextInt();
        System.out.println("ok, would you like to divied(1), subtracts(2), multiply(3), or add(4)?");
        int operation = scanner.nextInt();
        if (operation == 1){System.out.println("divied reselut = " + (number1 / number2));}
        if (operation == 2){System.out.println("subration result = " + (number1 - number2));}
        if (operation == 3){System.out.println("multiply result = " + (number1 * number2));}
        if (operation == 4){System.out.println("addition result = " + (number1 + number2));}

        System.out.println("how old are you?"); 
        double Age = scanner.nextDouble();
        if ( Age >= 15.5 ){System.out.println("since you are older than 15.5, you can drive");}
        else {System.out.println("since you are under 15.5, you cannot drive");}
        
        for (int i =10; i < 0; i--) {
            System.out.println(i);
         }
         System.out.println("explosion sfx");
    }

} 