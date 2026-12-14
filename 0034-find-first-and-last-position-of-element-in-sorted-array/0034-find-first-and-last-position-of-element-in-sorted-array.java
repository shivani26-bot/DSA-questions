class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        if(n==0) return new int[]{-1,-1};
        int leftMostIndex= lowerBound(nums, target);
        int rightMostIndex= upperBound(nums, target);
        return new int[]{leftMostIndex, rightMostIndex};      
    }
    
    private int lowerBound(int[] nums, int target){
        int low=0, high=nums.length-1;

        while(low<=high){
            int mid= low+(high-low)/2;
            if(nums[mid]<target){
                low=mid+1;
            }else if(nums[mid]>target){
                high=mid-1;
            }else{
                if(mid==0) return mid;
                else if(nums[mid-1]!=target) return mid;
                else high=mid-1; 
            }
        }
        return -1;
    }
           private int upperBound(int[] nums, int target){
        int low=0, high=nums.length-1;
        int n=nums.length;

        while(low<=high){
            int mid= low+(high-low)/2;
            if(nums[mid]<target){
                low=mid+1;
            }else if(nums[mid]>target){
                high=mid-1;
            }else{
                if(mid==n-1) return mid;
                else if(nums[mid+1]!=target) return mid;
                else low=mid+1; 
            }
        }
        return -1;
    }
}