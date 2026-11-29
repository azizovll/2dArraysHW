import java.util.Scanner;
public class Practice14 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int array[] = { 4, 12, 7, 20, 3, 15, 9 };
        System.out.print("Original: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.print("Enter a limit: ");
        int limit = scanner.nextInt();

        for (int i = 0; i < array.length; i++) {
            if (array[i] > limit) {
                array[i] = limit;
            }
        }

        System.out.print("Modified: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
