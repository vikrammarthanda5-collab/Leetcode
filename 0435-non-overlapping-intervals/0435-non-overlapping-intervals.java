class Meeting{
    int start,end;
    Meeting(int s,int e){
        start=s;
        end=e;
    }
}
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int lastend = Integer.MIN_VALUE;
        int count=0;
        for(int[] interval : intervals){
            if(interval[0]>=lastend) lastend=interval[1];
            else count+=1;
        }
        return count;
    }
}