class Solution {
public:
void rotate(vector<int>& nums, int k) {
        int start =0, end=nums.size()-1;
        while (start<end){
            swap(nums[start], nums[end]);
            start++;
            end--;
        }

        k = k%(nums.size());
        start = 0; end = k-1;
        while (start<end){
            swap(nums[start], nums[end]);
            start++; end--;
        }

        start = k; end = nums.size()-1;
        while (start<end){
            swap(nums[start], nums[end]);
            start++; end--;
        }
    }
};