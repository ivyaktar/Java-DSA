//task 2
public class H1 {
    public static void main(String[] args) {
        // Example inputs
        String S = "baddadda";
        String S1 = "dd";
        String S2 = "n";
       // Call the method
        modifyStrings(S, S1, S2);
    }

    public static void modifyStrings(String S, String S1, String S2) {
        String result = ""; // Resultant modified string
        int i = 0; // Index to traverse string S

        while (i < S.length()) {
            boolean match = true;

            // Check if S1 matches starting at index i
            if (i + S1.length() <= S.length()) {//Ensures there are enough characters left in S to match the length of S1. If not, matching is skipped.
                for (int j = 0; j < S1.length(); j++) {
                    if (S.charAt(i + j) != S1.charAt(j)) {// por por check
                        match = false;
                        break;
                    }
                }
            } else {
                match = false; // Not enough characters left to match S1
            }

            // If there's a match, replace S1 with S2
            if (match) {
                result += S2; // Add S2 to the result
                i += S1.length(); // Move the index ahead by the length of S1
            } else {
                // If no match, add the current character to the result
                result += S.charAt(i);
                i++;
            }
        }

        // Print the modified string
        System.out.println(result);
    }
}