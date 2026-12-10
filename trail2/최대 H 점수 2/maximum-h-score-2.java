import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int l = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++)
            a[i] = sc.nextInt();
        // Please write your code here.

        int answer = 0;

        // H를 1부터 N까지 하나씩 시도
        for (int h = 1; h <= n; h++)
        {
            int ok = 0; // 이미 h 이상인 수의 개수
            int almost = 0;  // 1 올리면 h가 되는 수의 개수

            for (int i = 0; i < n; i++)
            {
                if (a[i] >= h)
                {
                    ok++;
                } else if (a[i] == h-1)
                {
                    almost++;
                }
            }

            if (ok + Math.min(l, almost) >= h)
            {
                answer = h;
            }
        }
        System.out.println(answer);
    }
}