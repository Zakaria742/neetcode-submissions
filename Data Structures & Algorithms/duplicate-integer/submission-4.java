class Solution {
    private final Set<Integer> array = new HashSet<>();
    public boolean hasDuplicate(int[] nums) {
        for(int i: nums){
            array.add(i);
        }
        if(array.size() != nums.length){
            return true;
        }
        return false;
    }
}