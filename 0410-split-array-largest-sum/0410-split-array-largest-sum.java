class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;
        for(int n : nums){
            low = Math.max(low,n);
            high += n;
        }
        while(low <= high){
            int mid = low + (high - low)/2;
            if(canSplit(nums, k, mid)){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
    public boolean canSplit(int[] nums, int k, int maxSum){
        int subArray = 1;
        int currSum = 0;
        for(int i : nums){
            if(currSum + i > maxSum){
                subArray++;
                currSum = i;
            }
            else{
                currSum += i;
            }
        }
        return subArray <= k;
    }
}