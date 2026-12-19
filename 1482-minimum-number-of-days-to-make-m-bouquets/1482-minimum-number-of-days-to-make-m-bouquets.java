class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int low = Integer.MAX_VALUE;
        int high = 0;
        if((long) m*k > bloomDay.length) return -1;
        for(int i : bloomDay){
            low = Math.min(low, i);
            high = Math.max(high, i);
        }
        while(low <= high){
            int mid = low + (high - low) /2;
            if(isBloom(bloomDay, m, k, mid)){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
    public boolean isBloom(int[] bloomDay, int m, int k, int mid){
        int bouquet = 0;
        int consecutive = 0;
        for(int day : bloomDay){
            if(day <= mid){
                consecutive ++;
                if(consecutive == k){
                    bouquet++;
                    consecutive = 0;
                }
            }
            else{
                consecutive = 0;
            }
        }
        return bouquet >= m;
    }
}