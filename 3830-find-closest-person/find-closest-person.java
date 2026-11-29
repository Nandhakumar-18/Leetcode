class Solution {
    public int findClosest(int x, int y, int z) {
        int d1 = Math.abs(z - x), d2 = Math.abs(z - y);
        return (d1 < d2) ? 1 : (d2 < d1) ? 2 : 0;
    }
}