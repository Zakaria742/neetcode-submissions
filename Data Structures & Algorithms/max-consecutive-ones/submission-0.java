class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int sum = 0;
        for(int n: nums){
            if(n == 1){
                sum++;
            }else{
                max = (sum > max) ? sum : max;
                sum = 0;
            }
        }
        max = (sum > max) ? sum : max;
        return max;
    }
}