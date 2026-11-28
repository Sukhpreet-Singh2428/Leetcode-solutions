class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if(str1.charAt(0) != str2.charAt(0)) return "";
        StringBuilder ans = new StringBuilder();
        if(str1.length() <= str2.length()){
            ans.append(str1);
        }
        else{
            ans.append(str2);
        }

        while(ans.length() > 0){
            int i=0; 
            int j=0;
            int n = str1.length();
            int m = ans.length();
            while(i<n){
                if(j==m) j=0;
                if(str1.charAt(i) != ans.charAt(j)){
                    break;
                }
                i++;
                j++;
            }

            int u=0;
            int v=0;
            int p = str2.length();
            int q = ans.length();
            while(u<p){
                if(v==q) v=0;
                if(str2.charAt(u) != ans.charAt(v)){
                    break;
                }
                u++;
                v++;
            }

            if(i==n && j==m && u==p && v==q) return ans.toString();

            ans.deleteCharAt(m-1);
        }

        return ans.toString();
    }
}