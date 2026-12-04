class Solution {
    private final Set<Integer> array = new HashSet<>();
    public boolean hasDuplicate(int[] nums) {
        for(int i: nums){
            if(array.contains(i)) return true;
            array.add(i);
        }
        return false;
    }
}