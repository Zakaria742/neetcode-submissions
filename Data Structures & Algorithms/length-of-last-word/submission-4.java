class Solution {
    public int lengthOfLastWord(String s) {
        int size = s.length();
        boolean foundSpace = false;
        List<Character> arr = new ArrayList<>();
        for(int i = 0; i < size; i++){
            if(s.charAt(i) == ' '){
                foundSpace = true;
                continue;
            }else if(foundSpace && s.charAt(i) != ' '){
                foundSpace = false;
                arr.clear();
            }
            arr.add(s.charAt(i));
        }
        return arr.size();

    }
}
