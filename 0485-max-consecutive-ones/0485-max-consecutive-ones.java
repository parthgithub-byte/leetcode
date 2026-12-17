class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        List<Integer>zeroes = new ArrayList<>();
        zeroes.add(-1);

        for (int i=0; i<nums.length; i++){
            if (nums[i]==0){
                zeroes.add(i);
            }
        }

        zeroes.add(nums.length);
/**
* Eg: For nums = {1,1,0,1,1,1};
zeroes = {-1,2,6};
 */
        
        int diff = 0;

        for (int i=1; i<zeroes.size(); i++){
            diff = Math.max(diff, zeroes.get(i)-zeroes.get(i-1)-1);
        }

        return diff;
    }
}


/**
Test cases:

If: nums = {1}=>
zeroes={-1,1}
diff=> 1

If nums={0}=>
zeroes = {-1,0,1}
diff = 0

for nums={0,0}=> {-1,0,1,2} => diff=0;  for nums={1,1} => {-1,2} => diff=2;
for nums={1,0,1}=> {-1,1,3}=> diff=1
 */