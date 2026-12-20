import java.util.Scanner;
import java.lang.Math;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
        }
        // Please write your code here.

        // 이기는 경우는 2가지
        // 1. 1-> 2-> 3-> 1
        // 2. 1-> 3-> 2-> 1

        int firstWinA = 0;
        int firstWinB = 0;
        for (int i = 0; i < n; i++)
        {
            // 첫 번째의 경우
            if (b[i] == a[i] % 3 + 1)
            {
                firstWinA++;
            }

            // 두 번째의 경우
            if (a[i] == b[i] % 3 + 1)
            {
                firstWinB++;
            }
        }
        System.out.println(Math.max(firstWinA, firstWinB));
    }
}