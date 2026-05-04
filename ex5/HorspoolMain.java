package ex5;
import java.util.Scanner;

public class HorspoolMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String pattern = sc.nextLine();

        Horspool h = new Horspool();
        int result = h.search(text, pattern);

        System.out.println(result);
    }
}
class Horspool {
    private int[] shiftTable(String pattern) {
        int m = pattern.length();
        int[] table = new int[256];

        for (int i = 0; i < 256; i++) {
            table[i] = m;
        }

        for (int j = 0; j < m - 1; j++) {
            table[pattern.charAt(j)] = m - 1 - j;
        }

        return table;
    }

    public int search(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        int[] table = shiftTable(pattern);

        int i = m - 1;

        while (i < n) {
            int k = 0;
            while (k < m && pattern.charAt(m - 1 - k) == text.charAt(i - k)) {
                k++;
            }
            if (k == m) {
                return i - m + 1;
            } else {
                i += table[text.charAt(i)];
            }
        }
        return -1;
    }
}