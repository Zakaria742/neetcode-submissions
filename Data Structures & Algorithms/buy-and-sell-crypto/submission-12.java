class Solution {
    public int maxProfit(int[] prices) {
        int size = prices.length;
        if(size <= 1) return 0;
        int i = 0;
        int j = 1;
        int max = 0;
        while(i < size && j < size){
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
