package miniproject;
import javax.swing.*;
import javax.swing.SwingUtilities;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

/**
 * Interface graphique Swing : DrawingPanel + sélection modèle + tableau de bord.
 */
public class MnistApp extends JFrame {

    // --- DrawingPanel : grille 28x28 ---
    private static class DrawingPanel extends JPanel {
        private final boolean[][] grid = new boolean[28][28];
        private final int CELL = 16; // taille d'une case en pixels

        public DrawingPanel() {
            setPreferredSize(new Dimension(28 * CELL, 28 * CELL));
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createLineBorder(Color.GRAY));

            MouseAdapter ma = new MouseAdapter() {
                @Override public void mouseDragged(MouseEvent e) { paint(e); }
                @Override public void mousePressed(MouseEvent e) { paint(e); }

                private void paint(MouseEvent e) {
                    int col = e.getX() / CELL;
                    int row = e.getY() / CELL;
                    if (row >= 0 && row < 28 && col >= 0 && col < 28) {
                        grid[row][col] = true;
                        repaint();
                    }
                }
            };
            addMouseListener(ma);
            addMouseMotionListener(ma);
        }

        public void clear() {
            for (boolean[] row : grid) java.util.Arrays.fill(row, false);
            repaint();
        }

        /** Extrait un PixelVector depuis la grille (255 = noir, 0 = blanc) */
        public PixelVector toPixelVector() {
            int[] pixels = new int[784];
            for (int r = 0; r < 28; r++)
                for (int c = 0; c < 28; c++)
                    pixels[r * 28 + c] = grid[r][c] ? 255 : 0;
            return new PixelVector(pixels);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int r = 0; r < 28; r++) {
                for (int c = 0; c < 28; c++) {
                    g.setColor(grid[r][c] ? Color.BLACK : Color.WHITE);
                    g.fillRect(c * CELL, r * CELL, CELL, CELL);
                    g.setColor(Color.LIGHT_GRAY);
                    g.drawRect(c * CELL, r * CELL, CELL, CELL);
                }
            }
        }
    }

    // --- Composants principaux ---
    private final DrawingPanel drawingPanel = new DrawingPanel();
    private final JComboBox<String> modelSelector = new JComboBox<>(
        new String[]{"Naive Bayes", "Random Forest"});
    private final JLabel resultLabel = new JLabel("Résultat : —", SwingConstants.CENTER);
    private final JLabel accuracyLabel = new JLabel("Accuracy : —", SwingConstants.CENTER);

    private Classifier naiveBayes;
    private Classifier randomForest;

    public MnistApp(Classifier naiveBayes, Classifier randomForest) {
        super("MNIST Classifier");
        this.naiveBayes = naiveBayes;
        this.randomForest = randomForest;
        buildUI();
    }

    private void buildUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // --- Panneau de dessin (centre) ---
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Zone de dessin"));
        centerPanel.add(drawingPanel, BorderLayout.CENTER);

        // --- Boutons ---
        JButton clearBtn = new JButton("Effacer");
        JButton predictBtn = new JButton("Prédire");

        clearBtn.addActionListener(e -> drawingPanel.clear());
        predictBtn.addActionListener(e -> predict());

        JPanel btnPanel = new JPanel();
        btnPanel.add(clearBtn);
        btnPanel.add(predictBtn);
        centerPanel.add(btnPanel, BorderLayout.SOUTH);

        // --- Panneau de contrôle (droite) ---
        JPanel controlPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Tableau de bord"));
        controlPanel.add(new JLabel("Modèle :"));
        controlPanel.add(modelSelector);

        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        resultLabel.setForeground(Color.BLUE);
        accuracyLabel.setForeground(Color.DARK_GRAY);

        controlPanel.add(new JSeparator());
        controlPanel.add(resultLabel);
        controlPanel.add(new JSeparator());
        controlPanel.add(accuracyLabel);

        add(centerPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void predict() {
        Classifier model = modelSelector.getSelectedIndex() == 0 ? naiveBayes : randomForest;
        try {
            PixelVector pv = drawingPanel.toPixelVector();
            int label = model.predict(pv);
            String name = (label == 3) ? "TROIS (3)" : "CINQ (5)";
            resultLabel.setText("Résultat : " + name);
            accuracyLabel.setText(String.format("Accuracy [%s]: %.2f%%",
                model.getModelName(), model.getAccuracy()));
        } catch (ModelNotTrainedException e) {
            JOptionPane.showMessageDialog(this,
                "Modèle non entraîné !\n" + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- Main ---
    public static void main(String[] args) throws Exception {
        // Entraînement des modèles
        ArffBuilder builder = new ArffBuilder();
        builder.buildArff("chiffres.csv", "train-data.arff");

        Classifier nb = new NaiveBayesModel();
        Classifier rf = new RandomForestModel();

        nb.train("train-data.arff");
        rf.train("train-data.arff");

        // Lancement de l'interface
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MnistApp(nb, rf);}}}}
            