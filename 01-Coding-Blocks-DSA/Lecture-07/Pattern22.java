public class Pattern22 {
    public static void main(String[] args) {

        int n = 5;
        int i = 1;

        while (i <= n) {

            int j = 1;

            while (j <= n - i + 1) {
                System.out.print("* ");
                j++;
            }

            int space = 1;

            while (space <= (i - 1) * 2) {
                System.out.print("  ");
                space++;
            }

            j = 1;

            while (j <= n - i + 1) {
                System.out.print("* ");
                j++;
            }

            System.out.println();
            i++;
        }
    }
}