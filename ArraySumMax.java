import java.util.Scanner;

public class ArraySumMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = input.nextInt();

        int[] arr = new int[size];

        System.out.print("Enter " + size + " elements: ");
        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }

        int sum = 0;
        int max = arr[0];

        for (int i = 0; i < size; i++) {
            sum += arr[i];
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Sum = " + sum);
        System.out.println("Maximum = " + max);

        input.close();
    }
}