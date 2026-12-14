class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n != m) return false;

        int[] sfreq = new int[26];
        int[] tfreq = new int[26];

        for(int i = 0; i < n; i++){
            sfreq[s.charAt(i) - 'a']++;
            tfreq[t.charAt(i) - 'a']++;
        }
        
        
        if(Arrays.equals(sfreq, tfreq)) return true;

        return false;
    }
}
