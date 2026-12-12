class Solution {
    private int dp[][];
    private int memo(int i,int j,String word1,String word2){
        // BaseCase Condition
        if(i<0) return j+1; //if i completed so i should insert j elements
        if(j<0) return i+1; //if j completed so i should remove i elements

        if(dp[i][j]!=-1) return dp[i][j];
        
        // if Character are equal
        if(word1.charAt(i)==word2.charAt(j))
            return dp[i][j] = 0+memo(i-1,j-1,word1,word2);
        // Try All possible
        return dp[i][j] = 1+Math.min(memo(i-1,j-1,word1,word2),
                Math.min(memo(i-1,j,word1,word2),memo(i,j-1,word1,word2)));
    }
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        dp = new int[n][m];
        for(int[] row : dp) Arrays.fill(row,-1);
        return memo(n-1,m-1,word1,word2);
    }
}