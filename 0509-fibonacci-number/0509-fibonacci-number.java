class Solution {
    public int fib(int n) {
        if (n==0 || n==1) return n;
        int first = 0, second = 1;
        int i=1;
        while (i<n){
            int temp = second;
            second = first+second;
            first = temp;
            i++;
        }
        return second;
    }
}