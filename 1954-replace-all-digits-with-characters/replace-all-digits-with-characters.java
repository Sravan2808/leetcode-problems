class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i>0  && (s.charAt(i)>='0' && s.charAt(i)<='9')){
                int num = s.charAt(i)-'0';
                char preChar = s.charAt(i-1);
                sb.append((char)(preChar+num));
            }
            else sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}