class Solution {
    public int countSeniors(String[] details) {
        int number = 0;
        int age = 0;
        
        for(String detail: details){
            age = Integer.valueOf(detail.substring(11, 13));
            if(age > 60) number++;
        }
        return number;
    }
}