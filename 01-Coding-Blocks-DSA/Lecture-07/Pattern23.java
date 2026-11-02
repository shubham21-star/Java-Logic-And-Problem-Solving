public class Pattern23 {
    public static void main(String[] args) {

        int n = 5;
        int i = 1;

        while (i <= n) {

            int space = 1;

            while (space <= n - i) {
                System.out.print("  ");
                space++;
            }

            int j = 1;

            while (j <= 2 * i - 1) {
                System.out.print("1 ");
                j++;
            }

            System.out.println();
            i++;
        }
    }
}