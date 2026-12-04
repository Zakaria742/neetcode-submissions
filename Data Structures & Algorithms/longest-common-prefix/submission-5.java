class Solution {
    public String longestCommonPrefix(String[] strs) {
        int size = strs.length;
        String res = "";
        for(int i = 0; i < strs[0].length(); i++){
            char character = strs[0].charAt(i);
            for(int j = 0; j < size; j++){
                if(strs[j].length() <= i || strs[j].trim().isEmpty() || strs[j].charAt(i) != character){
                    return res;
                }
            }
            res += character;
        }
        return res;
    }
}