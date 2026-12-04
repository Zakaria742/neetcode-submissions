class Solution {
    private final Map<Integer, Integer> map = new HashMap<>();
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        for(int n: nums){
            if(map.containsKey(target - n)){
                break;
            }
            map.put(n, i++);
        }
        return new int[]{map.get(target - nums[i]), i};
    }
}
