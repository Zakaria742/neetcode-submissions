class Solution {
    private final Stack<Character> brackets = new Stack<>();
    private static final Map<Character, Character> map = new HashMap(Map.of(
        '[', ']',
        '(', ')',
        '{', '}'
    ));
    public boolean isValid(String s) {
        if(s.length() <= 1) return false;
        Character currentChar;
        for(int i = 0; i < s.length(); i++){
            currentChar = s.charAt(i);
            if(map.containsKey(currentChar)){
                brackets.push(currentChar);
            }else{
                if(brackets.size() <= 0 || currentChar != map.get(brackets.peek())){
                    return false;
                }
                brackets.pop();

            }
        }
        System.out.println(brackets.size());
        return (brackets.size() == 0) ? true : false;

    }

    
    

}
