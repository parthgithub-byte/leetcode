class Solution {
public:
    int climbStairs(int n) {
        if(n==1 or n==2) return n;
        int first = 1, second = 2;
        for (int i=3; i<=n; i++){
            int temp = second;
            second= second+first;
            first = temp;
        }

        return second;
    }
};

/*
eg:
n=4
1 1 1 1
1 2 1
2 1 1
1 1 2
2 2 

=> 5

so, if fibonacci series is considered as
0 1 2 3 4 5
0 1 1 2 3 5

slide upper line to start from 1, and lower one from the second 1.

1 2 3 4 5 6...
1 2 3 5 8 13...
*/