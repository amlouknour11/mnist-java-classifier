package miniproject;

import weka.classifiers.trees.RandomForest;
import weka.classifiers.Evaluation;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

import java.util.Random;

/**
 * Classifieur Random Forest encapsulant weka.classifiers.trees.RandomForest.
 */
public class RandomForestModel implements Classifier {

    private RandomForest model;
    private Instances dataset;
    private boolean isTrained = false;
    private double accuracy = 0.0;

    @Override
    public void train(String arffPath) throws ModelNotTrainedException, Exception {
        DataSource source = new DataSource(arffPath);
        dataset = source.getDataSet();
        dataset.setClassIndex(dataset.numAttributes() - 1);

        model = new RandomForest();
        model.setNumIterations(100); // 100 arbres
        model.buildClassifier(dataset);

        // Évaluation croisée 10-fold
        Evaluation eval = new Evaluation(dataset);
        eval.crossValidateModel(model, dataset, 10, new Random(1));
        accuracy = eval.pctCorrect();

        isTrained = true;
        System.out.println("[RandomForest] Accuracy: " + accuracy + "%");
    }

    @Override
    public int predict(PixelVector v) throws ModelNotTrainedException {
        if (!isTrained)
            throw new ModelNotTrainedException();
        try {
            weka.core.Instance instance = v.normalize().toWekaInstance(dataset);
            double result = model.classifyInstance(instance);
            String classValue = dataset.classAttribute().value((int) result);
            return classValue.equals("trois") ? 3 : 5;
        } catch (Exception e) {
            throw new ModelNotTrainedException("Erreur lors de la prédiction: " + e.getMessage(), e);
        }
    }

    @Override
    public double getAccuracy() { return accuracy; }

    @Override
    public String getModelName() { return "Random Forest"; }
}