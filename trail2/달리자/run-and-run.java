import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }
        // Please write your code here.
        int moveCount = 0;
        int sumCount = 0;
        int[] diff = new int[n];
        for (int i = 0; i < n; i++)
        {
           diff[i] = a[i] - b[i];
        }

        for (int i = 0; i < n; i++)
        {
            moveCount = moveCount + diff[i];
            sumCount += moveCount;
        }
        System.out.println(sumCount);
    }
}