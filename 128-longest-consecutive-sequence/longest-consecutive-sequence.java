class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n==0) return 0;

        HashSet<Integer> st = new HashSet<>();
        for(int it : nums){
            st.add(it);
        }

        int maxLen = 0;
        for(int it : st){
            int val = it;
            if(!st.contains(val-1)){
                int len = 1;
                while(st.contains(val+1)){
                    len++;
                    val++;
                }
                maxLen = Math.max(maxLen, len);
            }
        }

        return maxLen;
    }
}