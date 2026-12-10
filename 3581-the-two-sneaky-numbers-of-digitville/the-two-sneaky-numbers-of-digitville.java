class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        ArrayList<Integer> l = new ArrayList<>();
        int[] res = new int[2];
        int idx = 0;
        for(int n : nums){
            if(!l.contains(n)) l.add(n);
            else{
                res[idx] = n;
                idx++;
            }
        }
        return res;
    }
}