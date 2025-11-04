import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the length of the array: ");
        int n = input.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i = 0; i < n; i++){
            arr[i] = input.nextInt();
        }

        int min = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        int second_min = 1000000000;
        for (int i = 1; i < n; i++) {
            if (arr[i] != min && arr[i] < second_min) {
                second_min = arr[i];
            }
        }

        System.out.println("Second minimum element: " + second_min);

        input.close();
    }
}