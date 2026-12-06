public class pattern28 {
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

            // increasing number
            int j=row+1;
            while(j<=2*row+1){
                System.out.print(j+"\t");
                j++;
            }

            // decreasing number
            j=2*row;
            while(j>=row+1){
                System.out.print(j+"\t");
                j--;
            }

            System.out.println();

            space--;
            row++;
        }
    }
}