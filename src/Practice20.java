public class Practice20 {
    public static void main(String[] args) throws Exception {
        int array[][] = { { 2, 8, 3, 1 }, { 9, 4, 6, 5 }, { 7, 0, 11, 2 } };
        System.out.println("Matrix: ");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < array.length; i++) {
            int rowMax = array[i][0];
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > rowMax) {
                    rowMax = array[i][j];
                }
            }
            System.out.println("Row " + i + " max: " + rowMax);
        }
    }
}
