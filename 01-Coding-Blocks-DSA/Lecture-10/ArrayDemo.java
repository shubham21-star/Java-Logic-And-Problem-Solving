public class ArrayDemo {
    public static void main(String[] args){

        int arr[] = new int [5];
        System.out.println(arr);

        // int arr2[][] = new int [4][5];

        for(int i = 0; i<arr.length; i++){
            arr[i] = (i+1)*10;
        }

        // int newarr[] = arr;
        // newarr[0] = 10;
        // System.out.println(arr[0]);
        // System.out.println(newarr[0]);

        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

    }
    
}