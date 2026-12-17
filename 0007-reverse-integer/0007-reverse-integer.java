class Solution {
    public int reverse(int x) {
        int rev = 0;
        int maxi = Integer.MAX_VALUE;
        int mini = Integer.MIN_VALUE;
        int posUnit = maxi%10;
        int negUnit = mini%10;
        while (x!=0){
            int d=x%10;
            x=x/10;
            if (rev>maxi/10 || (rev==maxi/10 && d>posUnit)) return 0;
            if (rev<mini/10 || (rev==mini/10 && d<negUnit)) return 0;
            rev = rev*10 + d;
        }

        return rev;
    }
}