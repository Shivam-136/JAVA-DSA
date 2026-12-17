
import java.util.Arrays;

// backward terverls

// public class ReverseArray {
//     public static void main(String[] args) {
//         int arr[] = {1,2,3,4,5};

//         for(int i = arr.length-1; i>=0; i--){
//             System.out.println(arr[i]+ " ");
//         }
//     }
// }

// Two pointers

public class ReverseArray{
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int start = 0 ;
        int end = arr.length-1;
        
        while(start<end){

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }
}