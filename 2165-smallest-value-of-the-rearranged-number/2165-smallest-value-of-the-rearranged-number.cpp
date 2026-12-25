class Solution {
public:
    long long smallestNumber(long long num) {
        if (num==0) return 0;

        if (num>=0){
            string number = to_string(num);
            sort(number.begin(), number.end());
            int i=0;
            while(i<number.size()){
                if (number[i]!='0'){
                    break;
                }
                i++;
            }
            swap(number[0], number[i]);
            return stoll(number);
        }
        else{
            num*=-1;
            string number = to_string(num);
            sort(number.begin(), number.end());
            reverse(number.begin(), number.end());
            return -1*stoll(number);
        }
    }
};