class Solution {
    public boolean isVowel(char c){
        if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u' || c=='A' || c=='E' || c=='I' || c=='O' || c=='U')   return true;
        return false;
    }

    public String sortVowels(String s) {
        StringBuilder vowels = new StringBuilder();
        StringBuilder sb = new StringBuilder();
        for (char c: s.toCharArray()){
            if (isVowel(c)){
                vowels.append(c);
                sb.append('*');
            }
            else
                sb.append(c);
        }

        char[] sorted = vowels.toString().toCharArray();
        Arrays.sort(sorted);
        int index=0;
        for (int i=0; i<sb.length(); i++){
            if(sb.charAt(i)=='*'){
                sb.setCharAt(i, sorted[index++]);
            }
        }

        return sb.toString();
    }
}