import java.util.Scanner;

public class even_series_sum {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = input.nextInt();

        System.out.print("Sum of " + n + " numbers: ");
        System.out.println(sum(n));

        input.close();
    }

    static int sum(int n){
        if(n == 1) return 0;

        if(n % 2 == 0){
            return sum(n - 1) + n;
        }else{
            return sum(n - 1);
        }

    }
}
