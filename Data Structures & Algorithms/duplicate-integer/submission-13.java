class Solution {
    private final Set<Integer> array = new HashSet<>();
    public boolean hasDuplicate(int[] nums) {
        for(int i: nums){
            if(!array.add(i)) return true;
        }
        return false;
    }
}