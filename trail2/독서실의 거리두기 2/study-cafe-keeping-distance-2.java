import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String seats = sc.next();
        // Please write your code here.
        char[] c = new char[n];
        for (int i = 0; i < n; i++)
        {
            c[i] = seats.charAt(i);
        }

        int answer = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++)
        {
            if (c[i] == '0')
            {
                c[i] = '1';
            } else
            {
                continue;
            }

            int prev = -1;
            int minDist = Integer.MAX_VALUE;
            for(int j = 0; j < n; j++)
            {
                if (c[j] == '1')
                {
                    if (prev != -1)
                    {
                        minDist = Math.min(minDist, j - prev);
                    }
                    prev = j;
                }
            }
            answer = Math.max(answer, minDist);
            c[i] = '0';
        }
        System.out.println(answer);
    }
}