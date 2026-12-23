class Solution {
    public int max(int[] nums){
        
        int max = Integer.MIN_VALUE;
        for(int num : nums){
            if(num>max){
                max = num;
            }
        }
        return max;
    }
    public int sumD(int[] nums,int mid){
        int sum = 0;
        for(int num : nums){
            sum += (num + mid - 1)/mid;
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;
        int low = 1;
        int high = max(nums);
        while(low<=high){
            int mid = low+(high-low)/2;
            if(sumD(nums,mid)<=threshold){
                high = mid-1;
            }
            else{
                low = mid+1;
            }

        }
        return low;
    }
}