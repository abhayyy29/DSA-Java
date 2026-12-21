package AssesmentPrep;

public class LongestConsecutiveBFs {
    public static int longestConsecutive(int[] nums) {
        int maxLen = 0;

        for(int i =0; i<nums.length; i++){
            int count = 1;
            int current = nums[i];

            while(linearSearch(nums,current + 1)){
                current++;
                count++;
            }
             maxLen = Math.max(maxLen, count);
        }
           return maxLen; 
    }

    public static boolean linearSearch(int[] nums, int target){
        for(int num : nums){
            if(num  == target){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {102,3,101,100,4,2,1,5};
        System.out.println(longestConsecutive(nums));
    }
}
