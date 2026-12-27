class Solution {
public:
    long long findPermutationDifference(string s, string t) {
        map<char, vector<int>> mp1; 
        map<char, vector<int>> mp2;

        int n=s.size();

        for (int i=0; i<n; i++){
            mp1[s[i]].push_back(i);
        }

        for (int i=0; i<n; i++){
            mp2[t[i]].push_back(i);
        }

        long long total = 0;
        for (auto it: mp1){
            int ch = it.first;

            vector<int>&v1 = it.second;
            vector<int>&v2 = mp2[ch];

            for (int j=0; j<v1.size(); j++){
                total+=abs(v1[j]-v2[j]);
            }
        }

        return total;
    }
};