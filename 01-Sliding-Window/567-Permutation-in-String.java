
class Solution {

    public boolean checkInclusion(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        // If s1 is bigger, permutation is impossible
        if (m > n) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        // Step 1: Calculate character frequencies
        for (int i = 0; i < m; i++) {

            s1Count[s1.charAt(i) - 'a']++;

            windowCount[s2.charAt(i) - 'a']++;
        }

        // Step 2: Compare first window
        if (Arrays.equals(s1Count, windowCount)) {
            return true;
        }

        // Step 3: Apply sliding window
        for (int i = m; i < n; i++) {

            // Add incoming character
            windowCount[s2.charAt(i) - 'a']++;

            // Remove outgoing character
            windowCount[s2.charAt(i - m) - 'a']--;

            // Compare frequencies
            if (Arrays.equals(s1Count, windowCount)) {
                return true;
            }
        }

        return false;
    }
}
