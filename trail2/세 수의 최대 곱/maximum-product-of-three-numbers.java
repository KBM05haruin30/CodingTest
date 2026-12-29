import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Please write your code here.
        Arrays.sort(arr);
        int num1 = arr[0]*arr[1]*arr[n-1];
        int num2 = arr[0]*arr[n-2]*arr[n-1];
        int num3 = arr[n-3]*arr[n-2]*arr[n-1];
        System.out.println(Math.max(num1, Math.max(num2, num3)));

    }
}