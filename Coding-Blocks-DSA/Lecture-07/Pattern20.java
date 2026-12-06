

public class Pattern20{

    public static void main(String [] args){
        int n = 7;
        int space = n/2;
        int star = 1;
        int row = 0;
        while(row<n){
            // Space 
            int i = 0;
            while(i<space){
                System.out.print("  ");
                i++;
            }

            int j = 1;
            while(j<=star){
               if(j== 1 || j == star){
                 System.out.print("* ");
               }else{
                 System.out.print("  ");
               }
                j++;
            }


            // next line
            System.out.println();
            if(row<n/2){
                star+=2;
                space--;

            }else{
                star -= 2;
                space++;
            }

            row++;
        }
    }
}