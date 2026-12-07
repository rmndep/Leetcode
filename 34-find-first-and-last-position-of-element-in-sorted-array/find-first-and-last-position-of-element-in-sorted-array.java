class Solution {
    public int[] searchRange(int[] nums, int target) {
        int ars[]={-1,-1};
       int a= upperbound(nums, target);
       int b= lowerbound(nums, target);
        System.out.println(a+" "+b);
       return a>=0 || b>=0 ?new int []{b,a} : ars;
    }

    public int lowerbound(int[] arr, int target){
        int start=0;
        int end=arr.length-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;

            if(target==arr[mid]){
                ans=mid;
                end=mid-1;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }
    public int upperbound(int[]arr, int target){
      int start=0;
        int end=arr.length-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;

            if(target==arr[mid]){
                ans=mid;
                start=mid+1;
            }
            else if(arr[mid]>target){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return ans;
    }
}