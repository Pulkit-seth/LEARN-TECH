import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a number to find its factorial: ");
        int num = sc.nextInt();
         long factorial = 1;
        for(int i=1; i<=num; i++){
            factorial *= i;
        }
        System.out.println("Factorial of given " + num + " is: " + factorial);
        sc.close();
    }
}
