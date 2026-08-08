import java.util.*;

public class Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int k = sc.nextInt();

            int a1 = sc.nextInt();
            int b1 = sc.nextInt();
            int a2 = sc.nextInt();
            int b2 = sc.nextInt();

            int alice = a1 + a2;
            int bob = b1 + b2;

            int aliceWins = 0, bobWins = 0;

            if (a1 > b1) aliceWins++; else bobWins++;
            if (a2 > b2) aliceWins++; else bobWins++;

            boolean canBobWin = false;

            for (int a3 = 0; a3 <= k; a3++) {
                for (int b3 = 0; b3 <= k; b3++) {

                    if (a3 == b3) continue;

                    int finalAlice = alice + a3;
                    int finalBob = bob + b3;

                    int finalAliceWins = aliceWins;
                    int finalBobWins = bobWins;

                    if (a3 > b3) finalAliceWins++;
                    else finalBobWins++;

                    if (finalBob > finalAlice ||
                            (finalBob == finalAlice && finalBobWins > finalAliceWins)) {
                        canBobWin = true;
                        break;
                    }
                }
                if (canBobWin) break;
            }

            System.out.println(canBobWin ? "YES" : "NO");
        }
    }
}