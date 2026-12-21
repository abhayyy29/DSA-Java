package AssesmentPrep;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSumBFs {
    public static List<List<Integer>> threeSum(int[] nums){
        
        Set<List<Integer>> set = new HashSet<>();

        for(int i = 0; i<nums.length; i++){
            for(int j = i+1; j <nums.length; j++){
                for(int k = j + 1; k <nums.length; k++){
                    if(nums[i] + nums[j] + nums[k] == 0 ){
                        List<Integer> temp = Arrays.asList(
                            nums[i], nums[j], nums[k]
                        );
                        Collections.sort(temp);
                        set.add(temp);
                    }
                }
            }
        }
         return new ArrayList<>(set);
    }
    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
       System.out.println(threeSum(nums));
    }
}
