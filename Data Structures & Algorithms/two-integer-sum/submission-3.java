class Solution {
    private final Map<Integer, Integer> map = new HashMap<>();
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int diff = 0;
        for(int n: nums){
            diff = target - n;
            if(map.containsKey(diff)){
                break;
            }
            map.put(n, i++);
        }
        return new int[]{map.get(diff), i};
    }
}
