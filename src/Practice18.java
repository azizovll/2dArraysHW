public class Practice18 {
    public static void main(String[] args) throws Exception {
        int first[] = { 1, 2, 3, 4, 5, 6 };
        int second[] = { 1, 8, 3, 9, 5, 0 };

        System.out.print("First: ");
        for (int i = 0; i < first.length; i++) {
            System.out.print(first[i] + " ");
        }
        System.out.println();

        System.out.print("Second: ");
        for (int i = 0; i < second.length; i++) {
            System.out.print(second[i] + " ");
        }
        System.out.println();

        int matches = 0;
        for (int i = 0; i < first.length; i++) {
            if (first[i] == second[i]) {
                matches++;
            }
        }

        System.out.println("Matches: " + matches);
    }
}
