import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        // Please write your code here.
        int[] count = new int[101];

        for (int i = 0; i < 101; i++)
        {
            count[i] = -1;
        }

        for (int i = 0; i < N; i++)
        {
            int num = arr[i];
            if (count[num] == -1)
            {
                count[num] = 1;
            } else
            {
                count[num]++;
            }
        }

        int difcount = 0;
        int secondmin = -1;
        boolean multiVal = false;
        for (int i = 1; i < 101; i++)
        {
            if (count[i] != -1)
            {
                difcount++;
            }
            if (difcount == 2)
            {
                if (count[i] >= 2)
                {
                    System.out.println(-1);
                    multiVal = true;
                }else
                {
                    secondmin = i;
                }
                break;
            }
        }

        if (difcount == 1)
        {
            System.out.println(-1);
        }
        if (multiVal == false)
        {
            for (int i = 0; i < N; i++)
            {
                if(arr[i] == secondmin)
                {
                    System.out.println(i+1);
                }
            }
        }
    }
}