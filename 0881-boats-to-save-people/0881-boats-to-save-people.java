class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int count = 0;
        int start=0, end=people.length-1;
        while(start<=end){
            if (people[end]+people[start]<=limit){
                start++;
            }
            // else people[end] alone will always be lsser than equal to limit
            count++;
            end--;
        }

        return count;
    }
}