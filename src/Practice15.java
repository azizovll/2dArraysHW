public class Practice15 {
    public static void main(String[] args) throws Exception {
        int prices[] = { 10, 20, 15, 5, 25 };
        System.out.print("Prices: ");
        for (int i = 0; i < prices.length; i++) {
            System.out.print(prices[i] + " ");
        }
        System.out.println();

        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }
        double average = (double) total / prices.length;

        System.out.println("Total: " + total + "; average: " + average);
    }
}
