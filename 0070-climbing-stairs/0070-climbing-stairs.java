class Solution {
    public int climbStairs(int n) {
        if (n<=2) return n;
        int first = 1, second = 2;
        int i=2;
        while (i<n){
            int temp = second;
            second = first+second;
            first = temp;
            i++;
        }
        return second;
    }
}