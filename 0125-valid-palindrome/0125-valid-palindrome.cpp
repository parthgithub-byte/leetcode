class Solution {
public:
    bool palindrome(string &str, int start, int end){
        if (start>=end){
            return true;
        }

        bool same = (str[start]==str[end]);

        return same and (palindrome(str, start+1, end-1));
    }
    bool isPalindrome(string s) {
        string str="";
        for (int i=0; i<s.size(); i++){
            if ((s[i]>='a' and s[i]<='z') or (s[i]>='A' and s[i]<='Z') or (s[i]>='0' and s[i]<='9')){
                str.push_back(tolower(s[i]));
            }
        }

        return palindrome(str, 0, str.size()-1);
    }
};