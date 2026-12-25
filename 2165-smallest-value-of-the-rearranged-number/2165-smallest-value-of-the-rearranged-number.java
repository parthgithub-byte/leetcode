class Solution {
    public void reverse(char []arr, int start, int end){
        while(start < end){
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public long smallestNumber(long num) {
        if (num==0) return 0;
        char[] arr = String.valueOf(num).toCharArray();
        if (num<0){
            Arrays.sort(arr, 1, arr.length);
            reverse(arr, 1, arr.length-1);
        }
        else{
            Arrays.sort(arr);
            int i=0;
            while (arr[i]=='0'){
                i++;
            }
            char temp = arr[i];
            arr[i] = arr[0];
            arr[0] = temp;
        }
        return Long.parseLong(new String(arr));
    }
}