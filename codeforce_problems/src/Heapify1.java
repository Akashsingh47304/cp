import java.util.*;
public class Heapify1 {
    public static void main(String[] args) {
        System.out.println("enter the no. of test cases");
        Scanner sc = new Scanner(System.in);
        int m= sc.nextInt();
        while(m-->0){
            System.out.println("enter the size of array");
            int n= sc.nextInt();
            int arr[] = new int[n];
            System.out.println("enter the element in array:");
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            Map<Integer, List<Integer>> groups = new HashMap<>();

            // group indices by root
            for (int i = 1; i <= n; i++) {
                int x = i;
                while (x % 2 == 0) {
                    x /= 2;
                }
                groups.computeIfAbsent(x, k -> new ArrayList<>()).add(i);
            }

            boolean ok = true;

            for (int root : groups.keySet()) {
                List<Integer> indices = groups.get(root);
                List<Integer> values = new ArrayList<>();

                for (int idx : indices) {
                    values.add(arr[idx]);
                }

                Collections.sort(indices);
                Collections.sort(values);

                for (int i = 0; i < indices.size(); i++) {
                    if (!indices.get(i).equals(values.get(i))) {
                        ok = false;
                        break;
                    }
                }

                if (!ok) break;
            }

            System.out.println(ok ? "YES" : "NO");



        }
    }
}
