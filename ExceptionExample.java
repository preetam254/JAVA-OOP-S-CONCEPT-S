import java.util.Scanner;
public class ExceptionExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        try {
            int num = sc.nextInt();
            if (num < 0) {
                throw new NegativeException(num);
            }
            System.out.println("Number is: "+ num);
        }catch (Exception e) {
            System.out.println("An exception occurred.");
        }
    }
}

// Custom exception class
class NegativeException extends Exception {
    public NegativeException(int num) {
        super("Negative number entered: " + num);
    }
}

