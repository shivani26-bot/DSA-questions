class Solution {
    public boolean isPerfectSquare(int num) {
        long low=0,high=num-1;
        long target=num;
        if(num==1) return true;
       

        while(low<=high){
             long mid= low+(high-low)/2;
            long  product=mid*mid;

            if(product == target) return true;
            if(product < target){
                low=mid+1;
            }else if(product>target){
                high=mid-1;
            }
        }
        return false;
    }
}