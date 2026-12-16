
class Solution {
    public int rearrangeCharacters(String s, String target) {

        int[] sFreq = new int[26];
        int[] tFreq = new int[26];

        // Count characters in s
        for (int i = 0; i < s.length(); i++) {
            sFreq[s.charAt(i) - 'a']++;
        }

        // Count characters in target
        for (int i = 0; i < target.length(); i++) {
            tFreq[target.charAt(i) - 'a']++;
        }

        int ans = Integer.MAX_VALUE;

        // Find maximum possible copies
        for (int i = 0; i < 26; i++) {

            if (tFreq[i] > 0) {
                int count = sFreq[i] / tFreq[i];

                ans = Math.min(ans, count);
            }
        }

        return ans;
    }
}
