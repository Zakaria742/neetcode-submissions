class Solution {
    public int[] replaceElements(int[] arr) {
        int size = arr.length;
        for(int i = 0; i < size - 1; i++){
            int max = arr[size - 1];
            for(int j = size - 1; j > i; j--){
                max = (arr[j] > max) ? arr[j] : max;
            }
            arr[i] = max;
        }
        arr[size - 1] = -1;
        return arr;
    }
}