package programs;

import java.util.Arrays;

public class SortZerosOneTwo {
	
    public static void sortColors(int[] nums) {
        int start=0;
        int mid=0;
        int end=nums.length-1;

        while(mid<=end){
            if(nums[mid]==0){
                swap(nums,start,mid);
                start++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else if(nums[mid]==2){
                swap(nums,mid,end);
                end--;
            }                        
        }
    }
    public static void swap(int[] nums, int start, int mid) {
        int temp=nums[start];
        nums[start]=nums[mid];
        nums[mid]=temp;
        
    }

	public static void main(String[] args) {
		int nums[]= {2,0,2,1,1,0};		
		
		
		sortColors(nums);
	    System.out.println(Arrays.toString(nums));

	}

}
