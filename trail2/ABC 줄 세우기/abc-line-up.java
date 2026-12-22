import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] arr = new char[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next().charAt(0);
        }
        // Please write your code here.

        int count = 0;
        for (int i = 0; i < n; i++)
        {
            char target = (char) ('A' + i);

            int pos = 0;
            for (int j = 0; j < n; j++)
            {
                if (arr[j] == target)
                {
                    pos = j;
                }
            }
            while (pos != i)
            {
                char temp = arr[pos];
                arr[pos] = arr[pos-1];
                arr[pos-1] = temp;
                count++;
                pos--;
            }
        }
        System.out.println(count);
    }
}