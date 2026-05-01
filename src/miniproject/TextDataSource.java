package miniproject;
import java.io.*;
import java.util.*;

public class TextDataSource extends DataSource {

    // Mapping label int <-> nom textuel
    private static final Map<Integer, String> LABEL_TO_NAME = Map.of(3, "trois", 5, "cinq");
    private static final Map<String, Integer> NAME_TO_LABEL = Map.of("trois", 3, "cinq", 5);

    public TextDataSource(String path) { super(path); }

    @Override
    public List<MnistImage> readData() throws Exception {
        List<MnistImage> images = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                // Le label est en dernière position (textuel)
                String labelStr = parts[parts.length - 1].trim();
                int label = NAME_TO_LABEL.getOrDefault(labelStr, Integer.parseInt(labelStr));
                int[] pixels = new int[784];
                for (int i = 0; i < 784; i++)
                    pixels[i] = Integer.parseInt(parts[i].trim());
                images.add(new MnistImage(pixels, label));
            }
        }
        return images;}
    

    @Override
    public void writeData(List<MnistImage> images) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (MnistImage img : images) {
                StringBuilder sb = new StringBuilder();
                int[] pixels = img.getPixels();
                for (int i = 0; i < 784; i++) {
                    sb.append(pixels[i]);
                    sb.append(",");
                }
                // Label textuel à la fin
                String labelName = LABEL_TO_NAME.getOrDefault(img.getLabel(), 
                                    String.valueOf(img.getLabel()));
                sb.append(labelName);
                pw.println(sb);
            }
        }
    }

	@Override
	public void writeData(miniproject.List<MnistImage> Data) throws MnistIOException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void writeData(miniproject.List<MnistImage> Data) throws MnistIOException {
		// TODO Auto-generated method stub
		
	}
}