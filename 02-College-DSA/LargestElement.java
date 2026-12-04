public class LargestElement {
    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 80, 30};
        int max = arr[0];

        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Largest: " + max);
    }
}