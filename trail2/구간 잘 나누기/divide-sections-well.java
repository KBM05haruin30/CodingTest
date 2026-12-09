import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++)
            nums[i] = sc.nextInt();
        // Please write your code here.

        // 1. 배열의 최댓값과 배열의 전체합 구하기
        int total_sum = 0;
        int max_num = 0;
        for (int i = 0; i < n; i++)
        {
            if (max_num < nums[i])
            {
                max_num = nums[i];
            }
            total_sum += nums[i];
        }

        for (int x = max_num; x <= total_sum; x++)
        {
            int cur = 0;
            int count = 1;
            for (int i = 0; i < n; i++)
            {
                if (cur+nums[i] <= x)
                {
                    cur += nums[i];
                } else{
                    cur = nums[i];
                    count++;
                }
            }
            if (count <= m)
            {
                System.out.print(x);
                break;
            }
        }
    }
}