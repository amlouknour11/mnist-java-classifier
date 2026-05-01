package miniproject;

import java.util.*;

public class MnistDatasetBuilder {

    private List<MnistImage> allImages;

    public MnistDatasetBuilder(List<MnistImage> allImages) {
        this.allImages = allImages;
    }

    // Produit les n premiers "trois" et n premiers "cinq" (2n lignes)
    public List<MnistImage> createDataset(int n) {
        List<MnistImage> result = new ArrayList<>();
        int countTrois = 0, countCinq = 0;

        for (MnistImage img : allImages) {
            if (img.getLabel() == 3 && countTrois < n) {
                result.add(img);
                countTrois++;
            } else if (img.getLabel() == 5 && countCinq < n) {
                result.add(img);
                countCinq++;
            }
            if (countTrois == n && countCinq == n) break;
        }
        return result;
    }
}