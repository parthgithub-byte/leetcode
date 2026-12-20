class Solution {
    public int thirdMax(int[] nums) {
        TreeSet<Integer>st = new TreeSet<>();
        for (int i=0; i<nums.length; i++){
            st.add(nums[i]);

            if(st.size()>3){
                st.remove(st.first());
            }
        }

        if (st.size()==3)   return st.first();
        return st.last();
    }
}