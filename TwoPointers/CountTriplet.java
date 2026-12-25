package TwoPointers;

import java.util.Arrays;

public class CountTriplet {
    int countTriplets(int sum, int arr[]) {
       int count = 0;
       Arrays.sort(arr);
       for(int i = 0; i< arr.length - 2; i++){
           int left = i + 1;
           int right = arr.length - 1;
           
           while(left < right){
               int total = arr[i] + arr[left] + arr[right];
               
               if(total < sum){
                   count += right - left;
                   left++;
               }else{
                   right--;
               }
           }
       }
       return count;
        
    }
    public static void main(String[] args) {
        int[] arr = {5,1,3,4,7};
        CountTriplet  ab = new CountTriplet();
        System.out.println(ab.countTriplets(12, arr));
    }
} 