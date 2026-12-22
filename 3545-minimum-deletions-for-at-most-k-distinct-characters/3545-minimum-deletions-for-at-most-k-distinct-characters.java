class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        Arrays.sort(freq);
        int delete = 0;
        for(int i=0;i<26-k;i++){
            delete+=freq[i];
        }
        return delete;

    }
}