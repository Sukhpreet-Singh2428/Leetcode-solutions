class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> ans = new HashSet<>();

        int n = nums.length;

        for(int i=0; i<n; i++){
            
            int sum = -nums[i];
            HashMap<Integer, Integer> mp = new HashMap<>();
            for(int j=i+1; j<n; j++){
                mp.put(nums[j], j);
            }

            for(int j=i+1; j<n; j++){
                int rem = sum - nums[j];
                if(mp.containsKey(rem)){
                    int idx = mp.get(rem);
                    if(i!=j && i!=idx && j!=idx){
                        List<Integer> ls = new ArrayList<>();
                        ls.add(nums[i]);
                        ls.add(nums[j]);
                        ls.add(nums[idx]);
                        Collections.sort(ls);
                        ans.add(ls);
                    }
                }
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        for(List<Integer> ls : ans){
            res.add(ls);
        }
        return res;
    }
}