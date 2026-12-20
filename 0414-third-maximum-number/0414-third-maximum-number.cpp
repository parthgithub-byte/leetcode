class Solution {
public:
    int thirdMax(vector<int>& nums) {
        set<int>st;
        for (int i=0; i<nums.size(); i++){
            st.insert(nums[i]);

            if (st.size()>3){
                st.erase(st.begin());
            }
        }

        if (st.size()==3)   return *st.begin();
        else return *st.rbegin();
    }
};