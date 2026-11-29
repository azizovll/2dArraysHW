public class Practice17 {
    public static void main(String[] args) throws Exception {
        int array[] = { 1, 3, 5, 2, 4, 6};
        int doubled[] = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            doubled[i] = array[i] * 2;
        }

        System.out.print("Original: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.print("Doubled: ");
        for (int i = 0; i < doubled.length; i++) {
            System.out.print(doubled[i] + " ");
        }
        System.out.println();
    }
}
