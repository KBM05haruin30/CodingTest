import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] pigeonCur = new int[11];
        int[] pigeonCount = new int[11];
        int answer = 0;
        for (int i = 1; i < 11; i++)
        {
            pigeonCur[i] = -1;
        }
        for (int i = 0; i < N; i++) {
            int pigeon = sc.nextInt();
            int moveDir = sc.nextInt();
            if (pigeonCur[pigeon] != moveDir)
            {
                pigeonCur[pigeon] = moveDir;
                pigeonCount[pigeon]++;
            }
        }

        for (int i = 1; i < 11; i++)
        {
            if (pigeonCount[i] >= 2)
            {
                answer += pigeonCount[i]-1;
            }
        }
        System.out.println(answer);
        // Please write your code here.
    }
}