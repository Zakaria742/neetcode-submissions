class Solution {

    public boolean isAnagram(String s, String t) {
        int s_len = s.length();
        int t_len = t.length();
        if(t_len != s_len) return false;

        char[] a = s.toCharArray();
        Arrays.sort(a);
        char[] b = t.toCharArray();
        Arrays.sort(b);
        System.gc();
        for(int i = 0; i < s_len; i++){
            if(a[i] != b[i]) return false;
        }
        return true;
        
    }
}
