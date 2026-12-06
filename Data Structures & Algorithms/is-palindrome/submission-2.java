class Solution {
    public boolean isPalindrome(String s) {
        s = keepLatinLetters(s);
        System.out.println(s);
        int j = s.length() - 1;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) != s.charAt(j--) ) return false;
        }
        return true;
    }

    private String keepLatinLetters(String s){
        s = s.trim().toLowerCase();
        String res = s;
        List<Character> arr = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            char character = s.charAt(i);
            if( !arr.contains(character) && !Character.isDigit(character) && !Character.isLetter(character) ){
                String regex = "["+s.charAt(i)+"]";
                res = res.replaceAll(regex, "");
                arr.add(character);
            }
        }
        return res;
    }
}
