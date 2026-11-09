public class pattern25{
    public static void main(String[] args){
        int n=5;
        int star=1;
        int row=0;
        int space=n-1;
        int num=1;  

        while(row<n){

            //space
            int i=0;
            while(i<space){
                System.out.print("\t");
                i++;
            }
             
             //star
             int j=0;
             while(j<star){
                System.out.print(num+"\t");
                num++;
                j++;
             }
             System.out.println();

             star+=2;
             space--;
             row++;

        }

    }

}