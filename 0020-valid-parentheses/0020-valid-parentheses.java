class Solution {
    public boolean isValid(String s) {
        Deque<Character>st = new ArrayDeque<>();
        HashMap<Character, Character>mp = new HashMap<>();
        mp.put(')', '(');
        mp.put(']', '[');
        mp.put('}', '{');
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if (st.isEmpty()){
                st.push(c);
            }
            else{
                if (c=='(' || c=='[' || c=='{'){
                    st.push(c);
                }
                else{
                    if(st.peek()==mp.get(c)) st.pop();
                    else{
                        st.push(c);
                    }
                }
            }
        }
        return st.isEmpty();
    }
}