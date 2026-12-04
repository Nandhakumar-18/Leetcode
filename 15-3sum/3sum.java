class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> res = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            Set<Integer> seen = new HashSet<>();
            for(int j = i + 1; j < nums.length; j++){
                int req = -(nums[i] + nums[j]);
                if(seen.contains(req)){
                    List<Integer> triplet = Arrays.asList(nums[i], nums[j], req);
                    Collections.sort(triplet);
                    res.add(triplet);
                }
                seen.add(nums[j]);
            }
        }
        return new ArrayList<>(res);
    }
}