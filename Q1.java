import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the length of the array: ");
        int n = input.nextInt();

        int[] source_Array = new int[n];
        int[] destination_Array = new int[n];

        System.out.print("Enter the elements of the array: ");
        for(int i = 0; i < n; i++){
            source_Array[i] = input.nextInt();
        }

        for(int i = 0; i < n; i++){
            destination_Array[i] = source_Array[i];
        }

        System.out.println("Source Array: ");
        for(int i = 0; i < n; i++) System.out.print(source_Array[i] + " ");
        System.out.println();
        System.out.println("Copied Array: ");
        for(int i = 0; i < n; i++) System.out.print(destination_Array[i] + " ");

        input.close();
    }
}