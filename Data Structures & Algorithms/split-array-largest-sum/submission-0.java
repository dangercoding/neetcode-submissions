class Solution {
    public int splitArray(int[] nums, int k) {
      
     int low=0;
     int high=0;

     for (int num:nums){
        low= Math.max(low,num);
        high= high+num;
     } 

     while(low<=high){
        int mid = low+(high-low)/2;
        
        if(canBreak(nums,k,mid)){
            high = mid - 1;
        }else{
            low=mid+1;
        }
     }

     return low;
        
    }

    boolean canBreak(int[] nums, int k, int maxValue) {

        int count = 1;
        int currentSum = 0;

        for (int num : nums) {

            if (currentSum + num <= maxValue) {
                currentSum += num;
            } else {
                count++;
                currentSum = num;
            }
        }

        return count <= k;
    }
}