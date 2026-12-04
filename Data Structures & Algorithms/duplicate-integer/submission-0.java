class Solution {
    private final List<Integer> array = new ArrayList<>();
    public boolean hasDuplicate(int[] nums) {
        for(int i: nums){
            if(array.contains(i)){
                return true;
            }
            array.add(i);
        }
        return false;
    }
}