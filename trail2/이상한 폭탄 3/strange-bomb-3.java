import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] bombs = new int[n];
        for (int i = 0; i < n; i++)
            bombs[i] = sc.nextInt();
        // Please write your code here.
        int ans = 0;
        int total_cnt = 0;

        int minA = Integer.MAX_VALUE;
        int maxA = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++)
        {
            minA = Math.min(minA, bombs[i]);
            maxA = Math.max(maxA, bombs[i]);
        }
        for (int A = minA; A <= maxA; A++)
        {
            int cnt = 0;
            boolean[] trueBombs = new boolean[n];
            for (int i = 0; i < n; i++)
            {
                if (bombs[i] != A)
                {
                    continue;
                }
                for (int j = i+1; j < n; j++)
                {
                    if (bombs[j] == A && Math.abs(i-j) <= k)
                    {
                        trueBombs[i] = true;
                        trueBombs[j] = true;
                    }
                }
            }
            for (int i = 0; i < n; i++)
            {
                if (trueBombs[i])
                {
                    cnt++;
                }
            }
            total_cnt = Math.max(total_cnt, cnt);
            if (total_cnt == cnt && total_cnt != 0)
            {
                ans = A;
            }
        }
        System.out.println(ans);
    }
}