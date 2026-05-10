package Lab2OOP;

/**
 * Processes text stored in {@link StringBuffer} objects.
 *
 * @author Potetniev Oleksandr
 */
public class StringBufferTextProcessor {
    /**
     * Creates a text processor for {@link StringBuffer} values.
     */
    public StringBufferTextProcessor() {
    }

    /**
     * Removes all repeated occurrences of each word's first letter from the
     * rest of that word.
     *
     * @param text source text to process
     * @return processed text with repeated first letters removed
     * @throws IllegalArgumentException if {@code text} is {@code null}
     */
    public StringBuffer removeRepeatedFirstLetters(StringBuffer text) {
        if (text == null) {
            throw new IllegalArgumentException("Текст не може бути null.");
        }

        StringBuffer result = new StringBuffer();
        int index = 0;

        while (index < text.length()) {
            char currentCharacter = text.charAt(index);

            if (!Character.isLetter(currentCharacter)) {
                result.append(currentCharacter);
                index++;
                continue;
            }

            char firstLetter = currentCharacter;
            result.append(currentCharacter);
            index++;

            while (index < text.length() && Character.isLetter(text.charAt(index))) {
                char nextCharacter = text.charAt(index);

                if (!isSameLetter(nextCharacter, firstLetter)) {
                    result.append(nextCharacter);
                }

                index++;
            }
        }

        return result;
    }

    /**
     * Checks whether two characters represent the same letter ignoring case.
     *
     * @param firstCharacter first character to compare
     * @param secondCharacter second character to compare
     * @return {@code true} if both characters are the same letter
     */
    private boolean isSameLetter(char firstCharacter, char secondCharacter) {
        return Character.toLowerCase(firstCharacter) == Character.toLowerCase(secondCharacter);
    }
}
