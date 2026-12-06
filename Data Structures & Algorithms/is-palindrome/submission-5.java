class Solution {
    public boolean isPalindrome(String s) {
        s = keepLatinLetters(s).toLowerCase();
        System.gc();
        int j = s.length() - 1;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) != s.charAt(j--) ) return false;
        }
        return true;
    }

    private String keepLatinLetters(String s){
        String res = s;
        List<Character> arr = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            char character = s.charAt(i);
            if( !arr.contains(character) && !Character.isDigit(character) && !Character.isLetter(character) ){
                res = res.replaceAll("["+s.charAt(i)+"]", "");
                arr.add(character);
            }
        }
        return res;
    }
}
