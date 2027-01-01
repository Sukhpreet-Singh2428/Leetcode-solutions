class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int lvl = x;

        while(t > 0 && lvl < 100){
            if(lvl<70){
                if(t<fastRate) break;
                t -= fastRate;
            }
            else{
                if(t<slowRate) break;
                t -= slowRate;
            }

            lvl++;
        }

        return lvl;
    }
}