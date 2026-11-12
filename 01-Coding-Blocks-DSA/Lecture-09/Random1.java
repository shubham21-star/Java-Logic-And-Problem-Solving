public class Random1{
    public static void main(String[] args){

        int n=7;
        int row=0;
        

        while(row<n){

            if(row % 2 != 0){
            // Star print
                int i=0;
                while(i<n){
                    if( i % 2 == 0){
                        System.out.print("1 ");
                    }
                    else{
                        System.out.print("0 ");
                    }

                    i++;
                }
            }
            else{
                int j=0;
                while(j<n){
                    if(j % 2 == 0){
                        System.out.print("0 ");
                    }
                    else{
                        System.out.print("1 ");
                    }

                    j++;
                }
            }
            System.out.println();
            row++;
        }
    }
}