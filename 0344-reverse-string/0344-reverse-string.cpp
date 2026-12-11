class Solution {
public:
    void reversing(vector<char>&s, int start, int end){
        if(start>=end){
            return;
        }

        swap(s[start], s[end]);
        reversing(s, start+1, end-1);
    }
    void reverseString(vector<char>& s) {
        reversing(s, 0, s.size()-1);
    }
};