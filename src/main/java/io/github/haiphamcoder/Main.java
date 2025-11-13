package io.github.haiphamcoder;

public class Main {
    /**
     * Calculates the Levenshtein distance between two strings after normalizing
     * them.
     *
     * @param s1 the first input string
     * @param s2 the second input string
     * @return the minimum number of single-character edits required to transform
     *         {@code s1} into {@code s2}
     */
    public static int calculateLevenshteinDistance(String s1, String s2) {
        /**
         * Normalize input strings by converting to lowercase and trimming surrounding
         * whitespace.
         */
        String str1 = s1.toLowerCase().trim();
        String str2 = s2.toLowerCase().trim();

        int n = str1.length();
        int m = str2.length();

        /**
         * Handle empty string cases by returning the length of the other string.
         */
        if (n == 0) {
            return m;
        }
        if (m == 0) {
            return n;
        }

        int[][] dp = new int[n + 1][m + 1];

        /**
         * Initialize the first row and column to represent edit operations from or to
         * empty prefixes.
         */
        for (int i = 0; i <= n; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= m; j++) {
            dp[0][j] = j;
        }

        /**
         * Populate the dynamic programming matrix with the minimum edit operations.
         */
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                /**
                 * Use a substitution cost of 0 for matching characters or 1 otherwise.
                 */
                int cost = (str1.charAt(i - 1) == str2.charAt(j - 1)) ? 0 : 1;

                int deletionCost = dp[i - 1][j] + 1;
                int insertionCost = dp[i][j - 1] + 1;
                int substitutionCost = dp[i - 1][j - 1] + cost;

                dp[i][j] = Math.min(deletionCost, Math.min(insertionCost, substitutionCost));
            }
        }

        return dp[n][m];
    }

    /**
     * Converts a Levenshtein distance into a similarity score ranging from 0.0 to
     * 1.0.
     *
     * @param s1 the first input string
     * @param s2 the second input string
     * @return the similarity score where 1.0 indicates identical strings
     */
    public static double calculateSimilarity(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return 0.0;
        }

        int maxLength = Math.max(s1.length(), s2.length());

        if (maxLength == 0) {
            return 1.0;
        }

        int distance = calculateLevenshteinDistance(s1, s2);

        return 1.0 - ((double) distance / maxLength);
    }

    public static void main(String[] args) {
        String nameA = "Company A";
        String nameB = "Company A";
        String nameC = "Company X"; // Large difference

        System.out.println("--- Demo Algorithm: Levenshtein Distance ---");

        // Compare A and B (High similarity)
        int distAB = calculateLevenshteinDistance(nameA, nameB);
        double simAB = calculateSimilarity(nameA, nameB);
        System.out.printf("\nString 1: '%s'\nString 2: '%s'\n", nameA, nameB);
        System.out.printf("Distance: %d\n", distAB);
        System.out.printf("Similarity: %.4f\n", simAB);

        // Compare A and C (Low similarity)
        int distAC = calculateLevenshteinDistance(nameA, nameC);
        double simAC = calculateSimilarity(nameA, nameC);
        System.out.printf("\nString 1: '%s'\nString 3: '%s'\n", nameA, nameC);
        System.out.printf("Distance: %d\n", distAC);
        System.out.printf("Similarity: %.4f\n", simAC);
    }
}