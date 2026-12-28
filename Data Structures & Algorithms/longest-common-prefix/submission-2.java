class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length<=1)
            return strs[0];
        
        String ans = "";
        boolean done = false;
        for(int a=0;a<strs[0].length();a++) {
            for(int b=1;b<strs.length;b++) {
                if(a>=strs[b].length() || strs[0].charAt(a)!=strs[b].charAt(a))
                    done = true;
            }
            if(done)
                break;
            ans+=String.valueOf(strs[0].charAt(a));
        }
        return ans;
    }
}