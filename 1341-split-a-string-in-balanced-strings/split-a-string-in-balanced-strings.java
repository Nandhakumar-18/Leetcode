class Solution {
    public int balancedStringSplit(String s) {
        int count =0, res =0;
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == 'L') count--;
            else count++;
            if(count == 0) res++;
        }
        return res;
    }
}