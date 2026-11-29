import java.util.Scanner;
public class Practice16 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int scores[] = new int[6];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score " + (i + 1) + " (0-100): ");
            scores[i] = scanner.nextInt();
        }

        System.out.print("Scores: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();

        int passed = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                passed++;
            }
        }

        System.out.println("Passed: " + passed);
    }
}
