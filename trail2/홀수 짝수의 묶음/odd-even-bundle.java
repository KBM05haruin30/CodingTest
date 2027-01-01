import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] numbers = new int[N];
        for (int i = 0; i < N; i++) {
            numbers[i] = sc.nextInt();
        }
        // Please write your code here.
        int odd = 0;
        int even = 0;
        for (int i = 0; i < N; i++)
        {
            if (numbers[i] % 2 == 0)
            {
                even++;
            } else
            {
                odd++;
            }
        }
        int count = 0;
        while (odd != 0 || even != 0)
        {
            if (count % 2 == 0)
            {
                // 짝수 차례
                if (even != 0)
                {
                    even--;
                    count++;
                } else if (even == 0 && odd == 1)
                {
                    count--;
                    break;
                } else if (even == 0)
                {
                    odd = odd -2;
                    count++;
                }
            } else
            {
                // 홀수 차례
                if (odd != 0)
                {
                    odd--;
                    count++;
                } else
                {
                    break;
                }
            }
        }
        System.out.println(count);
    }
}