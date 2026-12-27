class Solution {
    int fun(int[] nums,int mid,int k){
        int sum = 0;
        for(int i = 0;i<nums.length;i++){
            sum += (nums[i] + mid - 1) / mid;
        }
        return sum;

       }
    public int smallestDivisor(int[] nums, int threshold) {
       
        int low = 1;
        int high = 0;
        for(int num:nums){
            high = Math.max(high,num);
        }
        int ans = -1;
    while(low<=high){
        int mid = low+(high-low)/2;
        int val = fun(nums,mid,threshold);
        if(val <= threshold){
            ans = mid;
            high = mid-1;
        }
        
        else{
            low = mid+1;
        }
    }
    return ans; 
    }
}