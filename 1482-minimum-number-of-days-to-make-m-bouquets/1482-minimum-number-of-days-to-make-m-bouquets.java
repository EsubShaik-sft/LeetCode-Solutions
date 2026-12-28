class Solution {
    public boolean possi(int[] nums,int days,int m,int k){
        int n = nums.length;
        int count = 0;
        int totaldays = 0;
        for(int i = 0;i<n;i++){
            if(nums[i]<=days){
                count++;
            }
            else{
                totaldays += (count/k);
                count = 0;
            }
        }
        totaldays += (count/k);
        return (totaldays>=m);
     
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        if((long)bloomDay.length<(long)m*k) return -1;
        for(int bloom:bloomDay){
            low = Math.min(low,bloom);
            high = Math.max(high,bloom);
        }
        while(low<=high){
            int mid = low+(high-low)/2;
            boolean check = possi(bloomDay,mid,m,k);
            if(check == true){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
}