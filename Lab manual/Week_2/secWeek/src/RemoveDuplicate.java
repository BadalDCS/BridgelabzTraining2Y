import java.util.Arrays;

public class RemoveDuplicate {
    static void main(String[] args) {
        int[]nums={1,1,1,2,2,3,4,4};
        int ans=removeDuplicates(nums);
        System.out.println(ans);
    }
    public static int removeDuplicates(int[] nums) {
        int x=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]){
                nums[x]=nums[i];
                x++;
            }
        }
        return x;
    }
}
