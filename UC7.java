
public class UC7 {

    /**
     * Inner Static Class to encapsulate a character and its 7-line banner pattern.
     * This follows the Principle of Encapsulation.
     */
    public static class CharacterPattern {
        private final char character;
        private final String[] pattern;

        /**
         * Constructor to initialize the character and its pattern.
         * @param character The char representation (e.g., 'O')
         * @param pattern An array of 7 strings representing the banner rows
         */
        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * @return The character associated with this pattern
         */
        public char getCharacter() {
            return character;
        }

        /**
         * @return The 7-line string array pattern
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Utility method to find a pattern for a specific character from an array of objects.
     * This demonstrates Abstraction and Separation of Concerns.
     * * @param target The character to look for
     * @param patterns Array of CharacterPattern objects
     * @return String array of the pattern, or 7 empty strings if not found
     */
    public static String[] getPatternForChar(char target, CharacterPattern[] patterns) {
        for (CharacterPattern cp : patterns) {
            if (cp.getCharacter() == target) {
                return cp.getPattern();
            }
        }
        return new String[]{"", "", "", "", "", "", ""}; // Return empty if not found
    }

    public static void main(String[] args) {
        // Define patterns for O, P, and S
        CharacterPattern charO = new CharacterPattern('O', new String[]{
            "  *** ",
            " *   * ",
            "*     *",
            "*     *",
            "*     *",
            " *    * ",
            "  *** "
        });

        CharacterPattern charP = new CharacterPattern('P', new String[]{
            "***** ",
            "*    *",
            "*    * ",
            "***** ",
            "* ",
            "* ",
            "* "
        });

        CharacterPattern charS = new CharacterPattern('S', new String[]{
            " **** ",
            "* ",
            "* ",
            " **** ",
            "     * ",
            "     * ",
            " **** "
        });

        // Store in an Array of Objects (Reusability & Scalability)
        CharacterPattern[] alphabet = {charO, charP, charS};

        // The word we want to display
        char[] word = {'O', 'O', 'P', 'S'};

        // Use StringBuilder for efficient row concatenation
        StringBuilder[] bannerRows = new StringBuilder[7];
        for (int i = 0; i < 7; i++) {
            bannerRows[i] = new StringBuilder();
        }

        // Build the banner by iterating through the word
        for (char c : word) {
            String[] pattern = getPatternForChar(c, alphabet);
            for (int i = 0; i < 7; i++) {
                bannerRows[i].append(pattern[i]).append("  "); // Add space between letters
            }
        }

        // Output the final banner
        for (StringBuilder row : bannerRows) {
            System.out.println(row.toString());
        }
    }
}
