class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length <= 1) return 0;
        int i = 0;
        int j = 1;
        int max = 0;
        while(i < prices.length && j < prices.length){
            if(prices[i] > prices[j]){
                i = j;
                j++;
            }else{
                max = Math.max(max, prices[j] - prices[i]);
                j++;
            }
        }
        return max;
    }


}
