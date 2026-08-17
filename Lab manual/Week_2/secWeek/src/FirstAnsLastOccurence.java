import java.util.Arrays;

public class FirstAnsLastOccurence {
    static void main(String[] args) {
        int[]arr={5,7,7,8,8,10};
        int target=8;
        int[]ans=searchRange(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    public static int[] searchRange(int[] nums, int target) {
        int end=right(nums,target);
        int start=left(nums,target);
        return new int[]{start,end};
    }
    public static int right(int[]arr,int target){
        int l=0;
        int r=arr.length-1;
        int idx=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==target){
                idx=mid;
                l=mid+1;
            }else if(target<arr[mid]){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return idx;
    }
    public static int left(int[]arr,int target){
        int l=0;
        int r=arr.length-1;
        int idx=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==target){
                idx=mid;
                r=mid-1;
            }else if(target<arr[mid]){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return idx;
    }
}
