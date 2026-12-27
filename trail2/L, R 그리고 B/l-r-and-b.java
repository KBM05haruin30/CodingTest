import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] board = new String[10];
        int xB = 0;
        int yB = 0;
        int xL = 0;
        int yL = 0;
        int xR = 0;
        int yR = 0;
        for (int i = 0; i < 10; i++) {
            board[i] = sc.next();
            for (int j = 0; j < board[i].length(); j++)
            {
                char c = board[i].charAt(j);
                if (c == 'B')
                {
                    xB = j;
                    yB = i;
                } else if (c == 'L')
                {
                    xL = j;
                    yL = i;
                } else if (c == 'R')
                {
                    xR = j;
                    yR = i;
                }
            }
        }

        // 일직선에 있을 때
        // x로
        boolean condx1 = (xB < xR) && (xR < xL);
        boolean condx2 = (xL < xR) && (xR < xB);
        boolean condy = (yB == yR) && (yR == yL);
        // y로
        boolean condy1 = (yB < yR) && (yR < yL);
        boolean condy2 = (yL < yR) && (yR < yB);
        boolean condx = (xB == xR) && (xR == xL);

        boolean xcond = condy && (condx1 || condx2);
        boolean ycond = condx && (condy1 || condy2);

        if (xcond || ycond)
        {
            System.out.println(Math.abs(xB-xL) + Math.abs(yB-yL)+1);
        } else
        {
            System.out.println(Math.abs(xB-xL) + Math.abs(yB-yL)-1);
        }
        // 그 외
        // Please write your code here.
    }
}