package miniproject;

/**
 * Lancée si le magic number du fichier MNIST est incorrect.
 */
public class InvalidMNISTFormatException extends Exception {
    /** @throws InvalidMNISTFormatException si magic number incorrect */
    public InvalidMNISTFormatException(String msg) { super(msg); }
    public InvalidMNISTFormatException(String msg, Throwable cause) { super(msg, cause); }

    public InvalidMNISTFormatException(int expected, int got) {
        this("Expected magic 0x" + Integer.toHexString(expected) + ", got 0x" + Integer.toHexString(got));
    }
}