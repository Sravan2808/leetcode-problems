class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for(char str : s.toCharArray()){
            if(str>='0' && str<='9'){
                int num = str-'0';
                if(num>first){
                    second = first;
                    first = num;
                }else if(num>second && num!=first) second = num;
            }
        }
        return second;
    }
}