import java.util.*;
public class TwoSum{
    static void main(String[] args) {
        int[]nums={2,7,11,15};
        int n=9;
        int[]ans=twoSum(nums,n);
        System.out.println(Arrays.toString(ans));
    }
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int left=target-nums[i];
            if(map.containsKey(left)){
                return new int[]{i,map.get(left)};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}