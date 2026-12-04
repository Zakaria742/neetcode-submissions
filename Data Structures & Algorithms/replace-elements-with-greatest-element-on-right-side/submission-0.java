class Solution {
    public int[] replaceElements(int[] arr) {
        int size = arr.length;
        int[] rightSide = new int[size];
        for(int i = 0; i < size - 1; i++){
            System.arraycopy(arr, i+1, rightSide, 0, size - i - 1);
            int max = Arrays.stream(rightSide).max().orElseThrow();
            arr[i] = max;

        }
        arr[size - 1] = -1;
        return arr;
    }
}