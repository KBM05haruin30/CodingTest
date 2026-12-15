import java.util.Scanner;
import java.lang.Math;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int p = sc.nextInt();
        char[] c = new char[M];
        int[] u = new int[M];
        for (int i = 0; i < M; i++) {
            c[i] = sc.next().charAt(0);
            u[i] = sc.nextInt();
        }
        // Please write your code here.

        // p번째 이후로 확실히 읽은 사람
        boolean[] mem = new boolean[N];
        for (int i = p-1; i < M; i++)
        {
            char m = c[i];
            int idx = m-'A';
            mem[idx] = true;
        }

        // 기준이 되는 u
        int stand = u[p-1];
        
        for (int i = 0; i <= p-2; i++)
        {
            if (u[i] == stand)
            {
                char m = c[i];
                int idx = m-'A';
                mem[idx] = true;
            }
        }

        if (stand == 0)
        {
            System.out.print("");
        } else
        {
            for (int i = 0; i < N; i++)
            {
                if (mem[i] == false)
                {
                    int idx = i + 'A';
                    System.out.print((char)idx + " ");
                }
            }
        }
    }
}