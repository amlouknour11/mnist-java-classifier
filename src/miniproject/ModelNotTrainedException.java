package miniproject;

/**
 * Lancée si predict() est appelé avant l'entraînement du modèle.
 */
public class ModelNotTrainedException extends Exception {
    public ModelNotTrainedException(String msg) { super(msg); }
    public ModelNotTrainedException(String msg, Throwable cause) { super(msg, cause); }
    public ModelNotTrainedException() { this("Model must be trained before prediction"); }
}