public class Pattern33 {
    public static void main(String[] args) {

        int n = 10;
        int space = n - 1;
        int star = 1;
        int row = 0;
        int num=n;

        while (row < n) {

            int i = 0;
            while (i < space) {
                System.out.print("   ");
                i++;
            }


            int j = 0;
            while (j < star) {

                if (j==star/2) {
                    System.out.print(" 0 ");
                    num--;
                }
                else if(j<star/2){
                    System.out.print(" "+ num + " ");
                    num++;
                }
                else {
                    System.out.print(" "+ num + " ");
                    num--;
                }

                j++;
            }

            System.out.println();

            row++;
            space--;
            star += 2;
        }
    }
}