class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            mp.put(c, mp.getOrDefault(c,0)+1);
        }

        int cnt = 0;
        while(mp.size() > k){
            int mini = Integer.MAX_VALUE;
            char ch = '1';
            for(char key : mp.keySet()){
                if(mp.get(key) < mini){
                    mini = mp.get(key);
                    ch = key;
                }
            }
            if(ch != '1'){
                cnt += mp.get(ch);
                mp.remove(ch);
            }
        }

        return cnt;
    }
}