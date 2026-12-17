package searching;

public class LinearSearch {
    public static void main(String[] args) {

        int arr[] = { 1, 2, 9, 4, 6 };
        int target = 9;
        int n = arr.length, ans = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                ans = i;
                break;
            }

        }
        System.out.println(ans);
    }
}
