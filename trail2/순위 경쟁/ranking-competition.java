import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[3];
        int count = 0;
        String abcPrev = "ABC";
        for (int i = 0; i < n; i++) {
            char c = sc.next().charAt(0);
            int s = sc.nextInt();
            String abcNext = "";
            int maxVal = Integer.MIN_VALUE;
            if (c == 'A')
            {
                arr[0] += s;
            } else if (c == 'B')
            {
                arr[1] += s;
            } else
            {
                arr[2] += s;
            }
            for (int j = 0; j < 3; j++)
            {
                maxVal = Math.max(maxVal, arr[j]);
            }
            for (int j = 0; j < 3; j++)
            {
                if (arr[j] == maxVal)
                {
                    char ch = (char)('A' + j);
                    abcNext += ch;
                }
            }
            if (!abcPrev.equals(abcNext))
            {
                count++;
                abcPrev = abcNext;
            }
        }
        System.out.println(count);
        // Please write your code here.
    }
}