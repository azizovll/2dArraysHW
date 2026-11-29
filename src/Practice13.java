import java.util.Scanner;
public class Practice13 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int array[] = { 5, 2, 8, 2, 7, 4, 9, 1 };
        System.out.print("Array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.print("Enter value to search: ");
        int search = scanner.nextInt();

        int index = -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == search && index == -1) {
                index = i;
            }
        }

        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Index: " + index);
        }
    }
}
