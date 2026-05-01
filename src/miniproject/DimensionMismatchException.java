package miniproject;

/**
 * Lancée si l'image fournie n'est pas exactement 28×28 pixels.
 */
public class DimensionMismatchException extends Exception {
    public DimensionMismatchException(String msg) { super(msg); }
    public DimensionMismatchException(String msg, Throwable cause) { super(msg, cause); }

    public DimensionMismatchException(int w, int h) {
        this("Expected 28x28, got " + w + "x" + h);
    }
}