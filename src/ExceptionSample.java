import java.util.Scanner;


public class ExceptionSample {
    public static void main(String[] args) {
        int factorial = 1;
        System.out.println("Enter a number");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number < 1 || number > 5) {
            RuntimeException runtimeException = new RuntimeException();
            throw runtimeException;
        }

        for(int counter = 1; counter <= number; counter++){
            factorial *= counter;
    }
        System.out.println("Factorial is " + factorial);
        System.out.println()
}
}