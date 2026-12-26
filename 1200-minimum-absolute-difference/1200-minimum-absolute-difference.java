class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        
        int minDiff = arr[arr.length-1] - arr[0];
        Deque<List<Integer>> stack = new ArrayDeque<>();
        for (int i=0; i<arr.length-1; i++){
            int diff = arr[i+1]-arr[i];
            if (stack.isEmpty()){
                stack.addLast(List.of(arr[i], arr[i+1]));
                minDiff = diff;
            }
            else{
                if (diff==minDiff){
                    stack.addLast(List.of(arr[i], arr[i+1]));
                }
                else if (diff<minDiff){
                    stack.clear();
                    minDiff = diff;
                    stack.addLast(List.of(arr[i], arr[i+1]));
                }
            }
        }

        ans.addAll(stack);

        return ans;
    }
}