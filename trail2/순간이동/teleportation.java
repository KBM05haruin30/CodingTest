import java.util.Scanner;
import java.lang.Math;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();
        // Please write your code here.

        // A에서 B로
        int distance1 = Math.abs(A-B);
        // A에서 x를 거쳐 y로 나온 다음 B로
        // A와 X 사이의 거리 + Y와 B 사이의 거리
        int distance2 = Math.abs(A-x) + Math.abs(B-y);

        // A에서 y를 거쳐 x로 나온 다음 B로
        // A와 Y 사이의 거리 + X와 B 사이의 거리
        int distance3 = Math.abs(A-y) + Math.abs(B-x);

        int answer = Math.min(distance1, Math.min(distance2, distance3));
        System.out.println(answer);
    }
}