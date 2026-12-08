
class Solution {
    public int countCharacters(String[] words, String chars) {

        int[] freq = new int[26];

        // Count frequency of characters in chars
        for (int i = 0; i < chars.length(); i++) {
            freq[chars.charAt(i) - 'a']++;
        }

        int sum = 0;

        // Check every word
        for (int i = 0; i < words.length; i++) {

            int[] temp = new int[26];
            String word = words[i];

            boolean good = true;

            // Count characters in current word
            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                temp[ch - 'a']++;
            }

            // Compare frequencies
            for (int j = 0; j < 26; j++) {

                if (temp[j] > freq[j]) {
                    good = false;
                    break;
                }
            }

            if (good) {
                sum += word.length();
            }
        }

        return sum;
    }
}
