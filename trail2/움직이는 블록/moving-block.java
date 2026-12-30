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
        int[] finalBlocks = new int[n];
        int sameblocks = totalBlocks / n;
        for (int i = 0; i < n; i++)
        {
            finalBlocks[i] = sameblocks;
        }
        
        int[] answerBlocks = new int[n];
        int answer = 0;
        for (int i = 0; i < n; i++)
        {
            answerBlocks[i] = blocks[i] - finalBlocks[i];
            if (answerBlocks[i] > 0)
            {
                answer += answerBlocks[i];
            }
        }
        System.out.println(answer);
    }
}