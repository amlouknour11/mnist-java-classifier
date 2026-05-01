package miniproject;

public class MnistImage implements Comparable<MnistImage> {
    private int[] pixels; // tableau de 784 valeurs (0-255)
    private int label;    // chiffre (0-9)

    public MnistImage(int[] pixels, int label) {
        if (pixels.length != 784)
            throw new IllegalArgumentException("pixels doit avoir 784 éléments");
        this.pixels = pixels;
        this.label = label;
    }

    public int[] getPixels() { return pixels; }
    public int getLabel() { return label; }

    public PixelVector toPixelVector() {
        return new PixelVector(pixels);
    }

    @Override
    public String toString() {
        return "MnistImage{label=" + label + ", pixels[0]=" + pixels[0] + "...}";
    }
}