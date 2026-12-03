class Solution {
    public int numberOfStableArrays(int zero, int one, int limit) {

        int MOD =  1000000007;

        int[][] dp0 = new int [zero + 1] [ one + 1];
        int[][] dp1 = new int [zero + 1] [ one + 1];

        //base cases

        for( int i = 1; i <= Math.min(zero, limit); i++) {
            dp0[i][0] = 1;
        }
        
        for(int j = 1; j <= Math.min(one, limit); j++) {
    dp1[0][j] = 1;
    
    }

    //dp

    for( int i = 0; i <= zero; i++) {

        for( int j = 0; j <= one; j++){

            if( i > 0 && j > 0) {

                for( int k = 1; k <= limit && k <= i; k++) {

                    dp0[i][j] = (int) ((dp0[i][j] +
                                (long) dp1[i - k][j]) % MOD);
                }
            }

            if( i > 0 && j > 0) {

                for( int k = 1; k <= limit && k <= j; k++) {

                    dp1[i][j] = (int) ((dp1[i][j] +
                    (long) dp0[i][ j - k]) % MOD);
                }
            }
        }
    }

    return (int) (((long) dp0[zero] [one] + dp1 [zero][one]) % MOD);
}
}