import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        // Please write your code here.
        // 현재 속도
        int speedCur = 1;
        // 현재 거리
        int meter = 0;
        // 남은 거리
        int rem = 0;


        // 속도가 v일 때, 1까지 내려오는 데 필요한 최소 거리
        int minV = 0;
        int minV1 = 0;

        // 매 초가  끝날 때마다

        int time = 0;
        while(true)
        {
            time++;
            meter += speedCur;
            if (meter == x)
            {
                break;
            }
            rem = x - meter;
            minV = (speedCur * (speedCur + 1)/2);
            minV1 = (((speedCur+1) * (speedCur + 2))/2);

            if (minV1 <= rem)
            {
                speedCur++;
            } else if (minV <= rem)
            {
                speedCur += 0;
            } else
            {
                speedCur--;
            }
        }
        System.out.println(time);
    }
}