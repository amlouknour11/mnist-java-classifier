package miniproject;

import java.io.*;
import java.util.*;

/**
 * Génère un fichier ARFF Weka depuis un fichier CSV MNIST.
 */
public class ArffBuilder {

    /**
     * Génère train-data.arff à partir du fichier CSV donné.
     * @param csvPath chemin vers le fichier CSV source
     * @param arffPath chemin de sortie .arff
     */
    public void buildArff(String csvPath, String arffPath) throws Exception {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {
            String line;
            while ((line = br.readLine()) != null)
                if (!line.isBlank()) lines.add(line.trim());
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(arffPath))) {
            // En-tête ARFF
            pw.println("@RELATION mnist_trois_cinq");
            pw.println();

            // 784 attributs numériques
            for (int i = 1; i <= 784; i++)
                pw.println("@ATTRIBUTE pixel_" + i + " NUMERIC");

            // Attribut nominal class
            pw.println("@ATTRIBUTE class {trois,cinq}");
            pw.println();
            pw.println("@DATA");

            // Données
            for (String line : lines) {
                String[] parts = line.split(",");
                StringBuilder sb = new StringBuilder();
                // 784 pixels
                for (int i = 0; i < 784; i++) {
                    sb.append(parts[i].trim());
                    sb.append(",");
                }
                // Label textuel (dernière colonne)
                sb.append(parts[784].trim());
                pw.println(sb);
            }
        }
        System.out.println("ARFF généré : " + arffPath);
    }
}