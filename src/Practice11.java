public class Practice11 {
    public static void main(String[] args) throws Exception {
        int array[] = { 2, 4, 6, 8, 1, 3, 5, 7 };
        System.out.print("Array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        int sum = 0;
        for (int i = 1; i < array.length; i += 2) {
            sum += array[i];
        }

        System.out.println("Sum: " + sum);
    }
}
