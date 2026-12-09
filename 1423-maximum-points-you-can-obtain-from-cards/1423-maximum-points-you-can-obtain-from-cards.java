class Solution {
    public int maxScore(int[] cardPoints, int k) {
         int lsum=0,rsum=0,msum=0;
        for(int i=0;i<k;i++){
            lsum+=cardPoints[i];
            msum=lsum;
        }
        int rind=cardPoints.length-1;
        for(int i=k-1;i>=0;i--){
            lsum-=cardPoints[i];
            rsum+=cardPoints[rind];
            rind-=1;
            msum=Math.max(msum,lsum+rsum);
        }
        return msum;
    }
}