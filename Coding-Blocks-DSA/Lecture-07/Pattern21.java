public class Pattern21 {
    public static void main(String[] args) {

        int n = 5;

        int i = 1;

        while (i <= n) {

            int j = 1;

            while (j <= i) {
                System.out.print("* ");
                j++;
            }

            int space = 1;

            while (space <= (n - i) * 2) {
                System.out.print("  ");
                space++;
            }

            j = 1;

            while (j <= i) {
                System.out.print("* ");
                j++;
            }

            System.out.println();
            i++;
        }

        i = n;

        while (i >= 1) {

            int j = 1;

            while (j <= i) {
                System.out.print("* ");
                j++;
            }

            int space = 1;

            while (space <= (n - i) * 2) {
                System.out.print("  ");
                space++;
            }

            j = 1;

            while (j <= i) {
                System.out.print("* ");
                j++;
            }

            System.out.println();
            i--;
        }
    }
}