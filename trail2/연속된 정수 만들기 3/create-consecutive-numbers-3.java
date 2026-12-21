import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        // Please write your code here.
        if ((a+1 == b) && (b+1 == c))
        {
            System.out.println(0);
        } else
        {
            int ab = b - a - 1;
            int bc = c - b - 1;
            if (ab < bc)
            {
                System.out.println(bc);
            } else
            {
                System.out.println(ab);
            }
        }
    }
}