class Solution {
    public int secondHighest(String s) {
        int n = s.length();

        int maxi = -1;
        int smaxi = -1;

        for(int i=0; i<n; i++){
            char c = s.charAt(i);

            if(c>='0' && c<='9'){
                int val = c-'0';
                if(val > maxi){
                    smaxi = maxi;
                    maxi = val;
                }
                else if(val > smaxi && val != maxi){
                    smaxi = val;
                }
            }
        }

        return smaxi;
    }
}