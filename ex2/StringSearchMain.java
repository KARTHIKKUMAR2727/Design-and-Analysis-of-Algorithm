package ex2;
import java.util.Scanner;

public class StringSearchMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String pattern = sc.nextLine();

        BruteForceSearch bfs = new BruteForceSearch();
        int result = bfs.search(text, pattern);

        System.out.println(result);
    }
}

class BruteForceSearch {
    public int search(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        for (int i = 0; i <= n - m; i++) {
            int j;
            for (j = 0; j < m; j++) {
                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                return i;
            }
        }
        return -1;
    }
}