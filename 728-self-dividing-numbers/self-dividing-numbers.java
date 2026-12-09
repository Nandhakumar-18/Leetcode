class Solution {
    
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> al = new ArrayList<>();
        while(left <= right){
            if(isDivisible(left)) al.add(left);
            left++;
        }
        return al;
    }

    static boolean isDivisible(int num){
        int temp = num;
        while(temp != 0){
            int digit = temp % 10;
            if(digit == 0 || num % digit != 0) return false;
            temp /= 10;
        }
        return true;
    }

}