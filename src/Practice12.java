import java.util.Scanner;
public class Practice12 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int array[] = new int[10];

        for (int i = 0; i < array.length; i++) {
            System.out.print("Enter element [" + i + "]: ");
            array[i] = scanner.nextInt();
        }

        System.out.print("Array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count: " + count);
    }
}
