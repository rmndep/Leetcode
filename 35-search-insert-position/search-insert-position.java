class Solution {
    public int searchInsert(int[] nums, int target) {
        
        int ans=find(nums,target);
        return ans;
    }

    public int find(int[] nums, int target){
        int start=0;
        int end=nums.length-1;
        int pos=0;
       
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return start;
    }
}