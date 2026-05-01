package miniproject;
import weka.classifiers.bayes.NaiveBayes;
import weka.classifiers.Evaluation;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

import java.util.Random;

/**
 * Classifieur Naive Bayes encapsulant weka.classifiers.bayes.NaiveBayes.
 */
public class NaiveBayesModel implements Classifier {

    private NaiveBayes model;
    private Instances dataset;
    private boolean isTrained = false;
    private double accuracy = 0.0;

    @Override
    public void train(String arffPath) throws ModelNotTrainedException, Exception {
        DataSource source = new DataSource(arffPath);
        dataset = source.getDataSet();
        // La dernière colonne est la classe
        dataset.setClassIndex(dataset.numAttributes() - 1);

        model = new NaiveBayes();
        model.buildClassifier(dataset);

        // Évaluation croisée 10-fold
        Evaluation eval = new Evaluation(dataset);
        eval.crossValidateModel(model, dataset, 10, new Random(1));
        accuracy = eval.pctCorrect();

        isTrained = true;
        System.out.println("[NaiveBayes] Accuracy: " + accuracy + "%");
    }

    @Override
    public int predict(PixelVector v) throws ModelNotTrainedException {
        if (!isTrained)
            throw new ModelNotTrainedException();
        try {
            weka.core.Instance instance = v.normalize().toWekaInstance(dataset);
            double result = model.classifyInstance(instance);
            // result est l'index de classe -> convertir en label
            String classValue = dataset.classAttribute().value((int) result);
            return classValue.equals("trois") ? 3 : 5;
        } catch (Exception e) {
            throw new ModelNotTrainedException("Erreur lors de la prédiction: " + e.getMessage(), e);
        }
    }

    @Override
    public double getAccuracy() { return accuracy; }

    @Override
    public String getModelName() { return "Naive Bayes"; }
}