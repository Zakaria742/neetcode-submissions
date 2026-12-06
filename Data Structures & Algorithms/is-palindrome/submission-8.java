class Solution {
    public boolean isPalindrome(String s) {

        s = s.trim().toLowerCase();
        if(s.length() == 0){
            return true;
        }
        int j = s.length() - 1;
        int i = 0;
        for(i = 0; i < s.length() && j >= 0; i++){
            while( i < s.length() && !Character.isLetter(s.charAt(i)) && !Character.isDigit(s.charAt(i)) ){
                i++;
            }
            while( j >= 0 && !Character.isLetter(s.charAt(j)) && !Character.isDigit(s.charAt(j)) ){
                j--;
            }
            if(j < 0 || i >= s.length()) break;
            if(s.charAt(i) != s.charAt(j--) ) return false;
        }
        return (i >= j) ? true : false;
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
