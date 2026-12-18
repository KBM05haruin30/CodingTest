import java.util.Scanner;
import java.lang.Math;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        // Please write your code here.

        int A = Math.min(a, Math.min(b, c));
        int C = Math.max(a, Math.max(b, c));
        int B = a + b + c - A - C;


        if ((A+1 == B) & (B+1 == C))
        {
            System.out.print(0);
        } else if ((A+2 == B) || (B+2 == C))
        {
            System.out.print(1);
        } else
        {
            System.out.print(2);
        }
    }
}