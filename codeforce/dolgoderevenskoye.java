import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();

            if (n % 2 == 0 && n % 4 != 0) {
                System.out.println("No");
            } else {
                System.out.println("Yes");
            }
        }

        sc.close();
    }
}