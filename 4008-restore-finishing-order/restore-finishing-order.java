class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        Set<Integer> set = new HashSet<>();
        for (int x : friends) set.add(x);
        int[] ans = new int[friends.length];
        int k = 0;
        for (int x : order) {
            if (set.contains(x)) ans[k++] = x;
        }
        return Arrays.copyOf(ans, k);
    }
}