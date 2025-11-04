import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the length of the array: ");
        int n = input.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i = 0; i < n; i++){
            arr[i] = input.nextInt();
        }

        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int second_max = -1000000000;
        for (int i = 1; i < n; i++) {
            if (arr[i] != max && arr[i] > second_max) {
                second_max = arr[i];
            }
        }

        System.out.println("Second maximum element: " + second_max);

        input.close();
    }
}