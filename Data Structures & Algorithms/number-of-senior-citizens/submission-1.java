class Solution {
    public int countSeniors(String[] details) {
        int number = 0;
        
        for(String detail: details){
            if(Integer.valueOf(detail.substring(11, 13)) > 60) number++;
        }
        return number;
    }
}