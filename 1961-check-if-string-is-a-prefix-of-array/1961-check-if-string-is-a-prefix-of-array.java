class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j=0;
        int n=s.length();
        for(int i=0;i<words.length;i++){
            for(char ch:words[i].toCharArray()){
                if(j<n && ch==s.charAt(j)){
                    j++;
                }else{
                    return false;
                }
            }
            if(j==n)return true;
        }
        return false;
    }
}