import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        String seats = sc.next();
        // Please write your code here.

        // 1. 가장 간격이 긴 1의 쌍을 찾는다.
        int maxDiff = 0;
        int prev = 0;
        int maxleft = 0;
        int maxright = 0;
        for (int i = 1; i < seats.length(); i++)
        {
            int diff = 0;
            char a = seats.charAt(i);
            if (a == '1')
            {
                diff = i - prev;
                if (maxDiff < diff)
                {
                    maxDiff = diff;
                    maxleft = prev;
                    maxright = i;
                }
                prev = i;
            }
        }

        // 2. 1의 쌍 사이 가운데에 1을 넣는다.
        char[] c = new char[N];
        for (int i = 0; i < N; i++)
        {
            c[i] = seats.charAt(i);
        }
        int middle = (maxright + maxleft)/2;
        c[middle] = '1';


        // 3. 이제 존재하는 값 중 가장 가까운 두 1의 거리를 구한다.
        int minDiff = Integer.MAX_VALUE;
        prev = 0;
        for (int i = 1; i < seats.length(); i++)
        {
            int diff = 0;
            char a = c[i];
            if (a == '1')
            {
                diff = i - prev;
                if (minDiff > diff)
                {
                    minDiff = diff;
                }
                prev = i;
            }
        }
        System.out.println(minDiff);

    }
}