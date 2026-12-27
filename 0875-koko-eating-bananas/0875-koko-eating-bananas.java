class Solution {
    

    public long fun(int[] nums,int hourly){
        long totalhrs = 0;
        int n = nums.length;
        for(int i = 0;i<n;i++){
            totalhrs += (long) Math.ceil((double)nums[i]/hourly);
        }
        return totalhrs;
    }
    public int minEatingSpeed(int[] piles, int h) {
     int low = 1;
     int high = 0;
     for(int pile : piles){
        high = Math.max(pile,high);
     }

     while(low<=high){
        int mid = low+(high-low)/2;
        long total = fun(piles,mid);
        if(total<=h){
            high = mid-1;
        }
        else{
            low = mid+1;
        }
     }
     return low;
    }
} 
    
