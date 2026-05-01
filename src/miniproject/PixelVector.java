package miniproject;

public class PixelVector implements Comparable<PixelVector> {
    private double[] values;

    public PixelVector(int[] pixels) {
        this.values = new double[pixels.length];
        for (int i = 0; i < pixels.length; i++)
            this.values[i] = pixels[i];
    }

    public PixelVector(double[] values) {
        this.values = values.clone();
    }

    // Normalise les valeurs dans [0.0, 1.0]
    public PixelVector normalize() {
        double[] normalized = new double[values.length];
        for (int i = 0; i < values.length; i++)
            normalized[i] = values[i] / 255.0;
        return new PixelVector(normalized);
    }

    // Convertit en instance Weka
    public weka.core.Instance toWekaInstance(weka.core.Instances dataset) {
        weka.core.Instance instance = new weka.core.DenseInstance(values.length);
        instance.setDataset(dataset);
        for (int i = 0; i < values.length; i++)
            instance.setValue(i, values[i]);
        return instance;
    }

    public double[] getValues() { return values; }

    @Override
    public int compareTo(PixelVector other) {
        // Comparaison par norme euclidienne
        double normThis = 0, normOther = 0;
        for (double v : this.values) normThis += v * v;
        for (double v : other.values) normOther += v * v;
        return Double.compare(normThis, normOther);
    }

    @Override
    public String toString() {
        return "PixelVector{length=" + values.length + "}";
    }
}