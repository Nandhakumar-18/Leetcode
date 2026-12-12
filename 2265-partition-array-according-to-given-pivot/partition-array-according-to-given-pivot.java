class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> less = new ArrayList<>();
        ArrayList<Integer> equal = new ArrayList<>();
        ArrayList<Integer> greater = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < pivot) less.add(nums[i]);
            else if(nums[i] > pivot) greater.add(nums[i]);
            else equal.add(nums[i]);
        }
        List<Integer> result = new ArrayList<>();
        result.addAll(less);
        result.addAll(equal);
        result.addAll(greater);
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}