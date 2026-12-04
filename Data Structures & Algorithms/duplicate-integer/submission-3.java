class Solution {
    private final Set<Integer> array = new LinkedHashSet<>();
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