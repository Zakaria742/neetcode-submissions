class Solution {
    private final Map<Integer, Integer> map = new HashMap<>();
    public int[] twoSum(int[] nums, int target) {
        System.gc();
        int i = 0;
        int j = 0;
        for(int n: nums){
            int diff = target - n;
            if(map.containsKey(diff)){
                j = i;
                i = map.get(diff);
                break;
            }
            map.put(n, i++);
        }
        System.out.println(map);
        return new int[]{i, j};
    }
}
