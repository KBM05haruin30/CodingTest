import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] blocks = new int[n];
        int totalBlocks = 0;
        for (int i = 0; i < n; i++) {
            blocks[i] = sc.nextInt();
            totalBlocks += blocks[i];
        }
        // Please write your code here.
        int sameblocks = totalBlocks / n;
        int answer = 0;
        for (int i = 0; i < n; i++)
        {
            int diff = blocks[i] - sameblocks;
            if (diff > 0)
            {
                answer += diff;
            }
        }
        System.out.println(answer);
    }
}