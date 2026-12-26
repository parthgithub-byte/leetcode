class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        
        int minDiff = arr[arr.length-1] - arr[0];
        for (int i=0; i<arr.length-1; i++){
            int diff = arr[i+1]-arr[i];
            if (ans.isEmpty()){
                ans.add(List.of(arr[i], arr[i+1]));
                minDiff = diff;
            }
            else{
                if (diff==minDiff){
                    ans.add(List.of(arr[i], arr[i+1]));
                }
                else if (diff<minDiff){
                    ans.clear();
                    minDiff = diff;
                    ans.add(List.of(arr[i], arr[i+1]));
                }
            }
        }

        return ans;
    }
}