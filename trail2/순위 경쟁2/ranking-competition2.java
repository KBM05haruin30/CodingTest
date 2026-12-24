import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int[] score = new int[2];
        boolean same = true;
        boolean winA = false;
        boolean winB = false;
        for (int i = 0; i < n; i++) {
            char c = sc.next().charAt(0);
            int s = sc.nextInt();
            if (c == 'A')
            {
                score[0] += s;
            } else
            {
                score[1] += s;
            }

            if (score[0] == score[1])
            {
                if (!(same == true && winA == false && winB == false))
                {
                    count++;
                }
                same = true;
                winA = false;
                winB = false;
            } else if (score[0] > score[1])
            {
                if (!(same == false && winA == true && winB == false))
                {
                    count++;
                }
                same = false;
                winA = true;
                winB = false;
            } else if (score[0] < score[1])
            {
                if (!(same == false && winA == false && winB == true))
                {
                    count++;
                }
                same = false;
                winA = false;
                winB = true;
            }

            // 3가지 경우
            // 1. score[0](A)와 score[1](B)가 같을 때
            // 2. socre[0](A)가 score[1](B)보다 클 때
            // 3. score[0](A)가 score[1](B)보다 작을 때
            // 이전 상태에서 변화가 일어나면 count++
        }
        System.out.println(count);
        // Please write your code here.
    }
}