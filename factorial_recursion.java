import java.util.Scanner;

public class factorial_recursion {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = input.nextInt();

        System.out.print("factorial of " + n + " : ");
        System.out.println(factorial(n));

        input.close();
    }

    static long factorial(int n){
        if(n == 1) return 1;

       return factorial(n - 1) * n;
    }
}
