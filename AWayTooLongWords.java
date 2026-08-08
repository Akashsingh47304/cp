import java.util.*;

public class AWayTooLongWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        while (n-- > 0) {
            String word = sc.next();

            if (word.length() > 10) {
                int middle = word.length() - 2;

                System.out.println(
                    word.charAt(0) + "" + middle + word.charAt(word.length() - 1)
                );
            } else {
                System.out.println(word);
            }
        }

        sc.close();
    }
}