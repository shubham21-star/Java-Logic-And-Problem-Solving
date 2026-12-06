public class Pattern32 {
    public static void main(String[] args) {
        int n = 5;
        int row = 1;
        int star = 1;
        int num = 1;
        while(row < n * 2){
            //star
          int i = 0;
          while(i < star){
            if(i % 2 == 0){
              System.out.print(num +" ");
    

            }
            else{
              System.out.print("* ");

            }
            
            i++;
          }
          //next line
          System.out.println();
          if(row < n){
            star+=2;
            num++;
          }
          else{
            star -= 2;
            num--;
          }
          row++;

        }
    }
    
}