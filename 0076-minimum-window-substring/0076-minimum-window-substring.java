class Solution {
    public String minWindow(String s, String t) {
        int[] freq = new int[256];
        int l=0,r=0,minlen=Integer.MAX_VALUE;
        int sind=-1,count=0;
        for (char ch : t.toCharArray()) freq[ch]++;
        while(r<s.length()){
            if(freq[s.charAt(r)]>0){
                count++;
            }
            freq[s.charAt(r)]--;
            while(count==t.length()){
                if((r-l+1)<minlen){
                    minlen=r-l+1;
                    sind=l;
                }
                freq[s.charAt(l)]++;
                if(freq[s.charAt(l)]>0){
                    count--;
                }
                l++;
            }
            r++;
        }
        return sind==-1?"":s.substring(sind,sind+minlen);
    }
}