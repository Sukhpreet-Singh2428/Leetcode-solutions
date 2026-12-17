class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] updated = new int[n];
        for(int i=0; i<n; i++){
            updated[i] = nums[i];
        }

        while(k-- > 0){
            for(int i=0; i<n; i++){
                if(i>0 && nums[i]>nums[i-1]) updated[i] += 1;
                if(i<n-1 && nums[i]<=nums[i+1]) updated[i] -= 1; 
            }
            for(int i=0; i<n; i++){
                nums[i] = updated[i];
            }
        }

        return nums;
    }
}