import java.util.Scanner;

public class MathMethods {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        
        long fact = factorial(n);
        System.out.println("Factorial of " + n + " = " + fact);
        
        boolean prime = isPrime(n);
        System.out.println(n + " is prime: " + prime);
        
        input.close();
    }
    
    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}