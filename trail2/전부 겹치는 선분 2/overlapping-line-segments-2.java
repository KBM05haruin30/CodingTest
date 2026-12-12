import java.util.Scanner;
import java.lang.Math;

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

        // 1. 하나씩 제거하기
        boolean overlap = false;
        for (int i = 0; i < n; i++)
        {
            int minX = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            for (int j = 0; j < n; j++)
            {
                if (i == j)
                {
                    continue;
                }

                if (maxX < x1[j])
                {
                    maxX = x1[j];
                }
                if (minX > x2[j])
                {
                    minX = x2[j];
                }
            }
            if (maxX <= minX)
            {
                overlap = true;
                break;
            }
        }
        if (overlap)
        {
            System.out.println("Yes");
        } else
        {
            System.out.println("No");
        }
    }
}