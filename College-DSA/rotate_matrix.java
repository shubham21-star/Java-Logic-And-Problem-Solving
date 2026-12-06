public class rotate_matrix {
    public static void main(String[] args) {

       int [][] arr = {{1,2,3,},
                         {5,6,7,},
                         {9,10,11,}};

       for (int j = 0; j < arr.length; j++) {
            for (int i = arr[0].length - 1; i >= 0; i--) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
    }
}