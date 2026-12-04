class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.trim().isEmpty()) return true;
        char[] array = t.toCharArray();
        char[] cList = new char[s.length()];
        int i = 0;
        for(char c: array){
            if(i >= s.length()) break;
            if(s.charAt(i) == c){
                cList[i] = c;
                i++;
            }

        }
        String value = new String(cList);
        if(value.equals(s)) return true;
        else return false;
    }
}