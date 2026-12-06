import java.util.Scanner;

public class highest_row{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        int n=3;
        int m=3;

        int[][] array1=new int[n][m];


        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                array1[i][j]=sc.nextInt();
            }
        }


        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(array1[i][j]>array1[i++][++j]){
                    System.out.println(array1[i][j]);
                }
                else{
                    System.out.println(array1[i+1][j+1]);
                }
            }
        }

    }
}