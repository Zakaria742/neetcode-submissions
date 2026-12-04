class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int sum = 0;
        for(int n: nums){
            sum = (n == 1) ? sum+1 : 0;
            max = (sum > max) ? sum : max;
        }
        return max;
    }
}