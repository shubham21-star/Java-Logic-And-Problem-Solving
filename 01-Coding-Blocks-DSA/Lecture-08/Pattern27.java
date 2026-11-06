public class pattern27 {
    public static void main(String[] args) {

        int n=5;
        int row=0;
        int star=1;
        int space=n-1;

        while(row<n){

            // space
            int i=0;
            while(i<space){
                System.out.print("\t");
                i++;
            }

            // increasing number
            int j=1;
            while(j<=row+1){
                System.out.print(j+"\t");
                j++;
            }

            // decreasing number
            j=row;
            while(j>=1){
                System.out.print(j+"\t");
                j--;
            }

            System.out.println();

            space--;
            star+=2;
            row++;
        }
    }
}