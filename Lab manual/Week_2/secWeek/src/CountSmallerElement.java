import java.util.*;
public class CountSmallerElement {
    static void main(String[] args) {
        int[]nums={8,1,2,2,3};
        int[]ans=smallerNumbersThanCurrent(nums);
        System.out.println(Arrays.toString(ans));
    }
    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int[]arr=new int[nums.length];
        int k=0;
        for(int n:nums){
            int num=n;
            int sum=0;
            for(int j:nums){
                if(j<num){
                    sum++;
                }
            }
            arr[k++]=sum;
        }
        return arr;
    }
}
