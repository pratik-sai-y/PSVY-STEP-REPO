import java.util.HashMap;
import java.util.Map;

/**
 * OOPSBannerAppUC8 uses a HashMap to store character patterns,
 * providing efficient retrieval and a highly modular structure.
 */
public class UC8 {

    /**
     * Utility method to initialize and return the character pattern map.
     * Uses HashMap for O(1) complexity retrieval.
     * @return A Map where the key is the Character and the value is its 7-line pattern.
     */
    public static Map<Character, String[]> getCharacterPatternMap() {
        Map<Character, String[]> patternMap = new HashMap<>();

        patternMap.put('O', new String[]{
            "  *** ",
            " * * ",
            "* *",
            "* *",
            "* *",
            " * * ",
            "  *** "
        });

        patternMap.put('P', new String[]{
            "***** ",
            "* * ",
            "* * ",
            "***** ",
            "* ",
            "* ",
            "* "
        });

        patternMap.put('S', new String[]{
            " **** ",
            "* ",
            "* ",
            " **** ",
            "     * ",
            "     * ",
            " **** "
        });

        return patternMap;
    }

    /**
     * Utility method to display the banner message.
     * This method separates the display logic from the data storage.
     * @param message The string to be displayed in banner format
     * @param patternMap The map containing character patterns
     */
    public static void displayBanner(String message, Map<Character, String[]> patternMap) {
        // We assume each character pattern has 7 rows
        int totalRows = 7;
        
        // Loop through each of the 7 rows
        for (int i = 0; i < totalRows; i++) {
            StringBuilder rowBuilder = new StringBuilder();
            
            // Loop through each character in the message
            for (char c : message.toUpperCase().toCharArray()) {
                String[] pattern = patternMap.get(c);
                
                if (pattern != null) {
                    rowBuilder.append(pattern[i]).append("  "); // Spacing between letters
                } else {
                    // Handle characters not in our map (optional)
                    rowBuilder.append("       "); 
                }
            }
            // Print the assembled row
            System.out.println(rowBuilder.toString());
        }
    }

    /**
     * Main method to execute the Banner Application.
     */
    public static void main(String[] args) {
        // Step 1: Initialize the patterns using our static utility method
        Map<Character, String[]> alphabetMap = getCharacterPatternMap();

        // Step 2: Define the message
        String message = "OOPS";

        // Step 3: Call the display function
        displayBanner(message, alphabetMap);
    }
}
