import java.util.Scanner;

public class Max_row {
    
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int m =2,n=3;
        int [][] arr = new int [m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                // arr[i][j] = Scanner.nextInt();
            }
        }
        for(int i=0;i<m;i++){
            int mx = arr[0][0];
            for(int j=0;j<n;j++){
                if(arr[i][j]>mx){
                    mx=arr[i][j];
                }
                else{
                arr[i][j] = arr[i++][j++];}
            }
        }
    }
}