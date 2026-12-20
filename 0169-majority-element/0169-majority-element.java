class Solution {
    public int majorityElement(int[] nums) {
        int cand = 0, cnt = 0;
        for (int x: nums){
            if (cnt==0){
                cand=x;
                cnt++;
            }
            else{
                if (x==cand){
                    cnt++;
                }
                else{
                    cnt--;
                }
            }
        }

        return cand;
    }
}