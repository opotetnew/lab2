package Lab2OOP;

/**
 * Demonstrates removing repeated first letters from words in a text.
 *
 * @author Potetniev Oleksandr
 */
public class Main {
    /**
     * Creates a demonstration entry point object.
     */
    public Main() {
    }

    /**
     * Runs the second laboratory work demonstration.
     *
     * @param args command-line arguments that are not used
     */
    public static void main(String[] args) {
        try {
            StringBuffer text = new StringBuffer(
                    "Tonight the city feels alive, and every streetlight shines through the rain. "
                            + "People hurry past small cafes, talking about dreams, music, and tomorrow. "
                            + "Some moments seem simple, but sometimes simple moments stay in memory forever."
            );

            StringBufferTextProcessor processor = new StringBufferTextProcessor();
            StringBuffer processedText = processor.removeRepeatedFirstLetters(text);

            System.out.println("Початковий текст:");
            System.out.println(text);
            System.out.println();

            System.out.println("Оброблений текст:");
            System.out.println(processedText);
        } catch (IllegalArgumentException exception) {
            System.err.println("Некоректні дані: " + exception.getMessage());
        } catch (Exception exception) {
            System.err.println("Помилка виконання програми: " + exception.getMessage());
        }
    }
}
