import java.util.Scanner;

public class series_sum_recursion {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = input.nextInt();

        System.out.print("Sum of " + n + " numbers: ");
        System.out.println(sum(n));

        input.close();
    }

    static int sum(int n){
        if(n == 1) return 1;

        return sum(n - 1) + n;
    }
}