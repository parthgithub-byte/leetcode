class Solution {
public:
    double fastPow(double x, long long n){
        if (n==0){
            return 1.0;
        }

        double half = fastPow(x, n/2);

        if (n%2==0){
            return half*half;
        }

        return half * half * x;
    }

    double myPow(double x, int n) {
        long long pow = n;
        if (pow<0){
            pow = -pow;
        }
        
        double ans = fastPow(x, pow);

        if (n<0) return 1/ans;
        return ans;    
    }
};