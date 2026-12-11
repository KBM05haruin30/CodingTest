import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] x2 = new int[n];
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
        }

        // Please write your code here.
        int maxX1 = Integer.MIN_VALUE;
        int minX2 = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++)
        {
            if (maxX1 < x1[i])
            {
                maxX1 = x1[i];
            }
            if (minX2 > x2[i])
            {
                minX2 = x2[i];
            }
        }
        if (maxX1 <= minX2)
        {
            System.out.println("Yes");
        } else
        {
            System.out.println("No");
        }
    }
}