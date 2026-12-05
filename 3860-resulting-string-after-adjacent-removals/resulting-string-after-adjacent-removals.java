class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(ans.length()>0){
                int d = Math.abs(ans.charAt(ans.length()-1)-ch);
                if(d==1 || d==25){
                    ans.deleteCharAt(ans.length()-1);
                    continue;
                }
            }
            ans.append(ch);
        }
        return ans.toString();
    }
}