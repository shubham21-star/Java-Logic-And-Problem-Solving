public class pattern29 {
    public static void main(String[] args) {

        int n=5;
        int row=0;
        int space=n-1;

        while(row<n){

            // space
            int i=0;
            while(i<space){
                System.out.print("\t");
                i++;
            }

            // first number
            System.out.print((row+1)+"\t");

            // zero
            int j=0;
            while(j<2*row-1){
                System.out.print("0\t");
                j++;
            }

            // last number
            if(row>0){
                System.out.print((row+1)+"\t");
            }

            System.out.println();

            space--;
            row++;
        }
    }
}