package ex7;
import java.util.PriorityQueue;
import java.util.Scanner;

public class HuffmanCodingMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        char[] chars = new char[n];
        int[] freq = new int[n];

        for (int i = 0; i < n; i++) {
            chars[i] = sc.next().charAt(0);
            freq[i] = sc.nextInt();
        }

        HuffmanCoding hc = new HuffmanCoding();
        Node root = hc.buildTree(chars, freq);
        hc.printCodes(root, "");
    }
}
class Node {
    char ch;
    int freq;
    Node left, right;

    Node(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
    }
}

class HuffmanCoding {
    public Node buildTree(char[] chars, int[] freq) {
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.freq - b.freq);

        for (int i = 0; i < chars.length; i++) {
            pq.add(new Node(chars[i], freq[i]));
        }

        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();

            Node newNode = new Node('\0', left.freq + right.freq);
            newNode.left = left;
            newNode.right = right;

            pq.add(newNode);
        }

        return pq.poll();
    }

    public void printCodes(Node root, String code) {
        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " " + code);
        }

        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }
}