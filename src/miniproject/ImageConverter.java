package miniproject;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;

public class ImageConverter {

    // imageToText : lit une image PNG 28x28 et sauvegarde les intensités en CSV
    public void imageToText(String imagePath) throws Exception {
        BufferedImage img = ImageIO.read(new File(imagePath));

        int w = img.getWidth();
        int h = img.getHeight();
        if (w != 28 || h != 28)
            throw new DimensionMismatchException(w, h);

        String csvPath = imagePath.replaceAll("\\.png$", ".csv");
        try (PrintWriter pw = new PrintWriter(new FileWriter(csvPath))) {
            StringBuilder sb = new StringBuilder();
            for (int y = 0; y < 28; y++) {
                for (int x = 0; x < 28; x++) {
                    int rgb = img.getRGB(x, y);
                    // Extraction du canal gris (ou luminosité)
                    int gray = (rgb >> 16) & 0xFF; // canal rouge si image grise
                    if (x > 0) sb.append(",");
                    sb.append(gray);
                }
            }
            pw.println(sb);
        }
    }

    // textToImage : lit un CSV de 784 valeurs et génère un fichier .png
    public void textToImage(String textPath) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(textPath))) {
            String line = br.readLine();
            if (line == null) throw new IOException("Fichier vide");

            String[] parts = line.split(",");
            if (parts.length != 784)
                throw new DimensionMismatchException(parts.length, 1);

            BufferedImage img = new BufferedImage(28, 28, BufferedImage.TYPE_BYTE_GRAY);
            for (int i = 0; i < 784; i++) {
                int val = Integer.parseInt(parts[i].trim());
                int rgb = (val << 16) | (val << 8) | val; // niveaux de gris
                img.setRGB(i % 28, i / 28, rgb);
            }

            String pngPath = textPath.replaceAll("\\.csv$|\\.txt$", ".png");
            ImageIO.write(img, "png", new File(pngPath));
        }
    }
}