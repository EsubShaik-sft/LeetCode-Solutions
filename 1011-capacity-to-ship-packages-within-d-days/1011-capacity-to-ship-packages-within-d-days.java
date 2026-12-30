class Solution {
    int fun(int[] weights,int cap){
        int load = 0;
        int trip = 1;
         int n = weights.length;
        for(int i = 0;i<n;i++){
            if(load+weights[i]>cap){
                trip+=1;
                load = weights[i];
            }
            else{
                load+=weights[i];
            }
        }
        return trip;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low = Integer.MIN_VALUE;
        int high = 0;
    
        int sum = 0;
        int n = weights.length;
        for(int i = 0;i<n;i++){
           low = Math.max(low,weights[i]);
            sum += weights[i];
        }
        
        high = sum;
        while(low<=high){
            int mid = low+(high-low)/2;
            int val = fun(weights,mid);
            if(val<=days){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
}