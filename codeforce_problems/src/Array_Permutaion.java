import java.util.*;

public class Array_Permutaion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {

            int n = sc.nextInt();

            HashMap<Integer, Integer> pos = new HashMap<>();

            for (int i = 1; i <= n; i++) {
                int x = sc.nextInt();
                pos.put(x, i);
            }

            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            boolean res = true;

            for (int i = 1; i < n; i++) {
                if (pos.get(a[i - 1]) > pos.get(a[i])) {
                    res = false;
                    break;
                }
            }

            System.out.println(res ? "YES" : "NO");
        }
    }
}