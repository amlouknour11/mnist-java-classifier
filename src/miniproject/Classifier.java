package miniproject;

/**
 * Interface fonctionnelle pour les classifieurs MNIST.
 */
@FunctionalInterface
public interface Classifier {
    /**
     * Entraîne le modèle à partir d'un fichier ARFF.
     * @throws ModelNotTrainedException si l'entraînement échoue
     * @throws Exception si le fichier est invalide
     */
    void train(String arffPath) throws ModelNotTrainedException, Exception;

    /**
     * Prédit le label d'un vecteur de pixels.
     * @throws ModelNotTrainedException si predict() appelé sans entraînement
     */
    int predict(PixelVector v) throws ModelNotTrainedException;

    /** @return le taux de précision global (accuracy) */
    double getAccuracy();

    /** @return le nom du modèle */
    String getModelName();
}