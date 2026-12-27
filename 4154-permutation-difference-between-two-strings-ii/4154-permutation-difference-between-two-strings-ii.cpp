class Solution {
public:
    long long findPermutationDifference(string s, string t) {
        vector<int>mp1[26]; 
        vector<int>mp2[26];

        int n=s.size();

        for (int i=0; i<n; i++){
            mp1[s[i]-'a'].push_back(i);
        }

        for (int i=0; i<n; i++){
            mp2[t[i]-'a'].push_back(i);
        }

        long long total = 0;
        for (int i=0; i<26; i++){
            vector<int>&v1 = mp1[i];
            vector<int>&v2 = mp2[i];

            for (int j=0; j<v1.size(); j++){
                total+=abs(v1[j]-v2[j]);
            }
        }

        return total;
    }
};