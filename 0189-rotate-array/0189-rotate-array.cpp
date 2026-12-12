class Solution {
public:
    void rotation(vector<int>& nums, int start, int end) {
        if (start >= end) {
            return;
        }

        swap(nums[start], nums[end]);
        rotation(nums, start + 1, end - 1);
    }

    void rotate(vector<int>& nums, int k) {
        int n = nums.size();
        k = k % (nums.size());

        rotation(nums, 0, n-1);
        rotation(nums, 0, k-1);
        rotation(nums, k, n-1);
    }
};