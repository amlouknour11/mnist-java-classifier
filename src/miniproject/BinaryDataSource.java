package miniproject;
import java.io.*;
import java.util.*;

public class BinaryDataSource extends DataSource {
    private static final int MAGIC_IMAGES = 0x803; // 2051
    private static final int MAGIC_LABELS = 0x801; // 2049

    private String imagesPath;
    private String labelsPath;

    public BinaryDataSource(String imagesPath, String labelsPath) {
        super(imagesPath);
        this.imagesPath = imagesPath;
        this.labelsPath = labelsPath;
    }

    @Override
    public List<MnistImage> readData() throws Exception {
        List<MnistImage> images = new ArrayList<>();

        DataInputStream imgStream = new DataInputStream(
            new BufferedInputStream(new FileInputStream(imagesPath)));
        DataInputStream lblStream = new DataInputStream(
            new BufferedInputStream(new FileInputStream(labelsPath)));

        // Vérification magic numbers
        int magicImg = imgStream.readInt();
        if (magicImg != MAGIC_IMAGES)
            throw new InvalidMNISTFormatException(MAGIC_IMAGES, magicImg);

        int magicLbl = lblStream.readInt();
        if (magicLbl != MAGIC_LABELS)
            throw new InvalidMNISTFormatException(MAGIC_LABELS, magicLbl);

        int numImages = imgStream.readInt();
        imgStream.readInt(); // rows (28)
        imgStream.readInt(); // cols (28)
        lblStream.readInt(); // num labels

        for (int i = 0; i < numImages; i++) {
            int[] pixels = new int[784];
            for (int j = 0; j < 784; j++)
                pixels[j] = imgStream.readUnsignedByte();
            int label = lblStream.readUnsignedByte();
            images.add(new MnistImage(pixels, label));
        }

        imgStream.close();
        lblStream.close();
        return images;
    }

    @Override
    public void writeData(List<MnistImage> images) throws Exception {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(imagesPath))) {
            dos.writeInt(MAGIC_IMAGES);
            dos.writeInt(images.size());
            dos.writeInt(28);
            dos.writeInt(28);
            for (MnistImage img : images)
                for (int p : img.getPixels())
                    dos.writeByte(p);
        }
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(labelsPath))) {
            dos.writeInt(MAGIC_LABELS);
            dos.writeInt(images.size());
            for (MnistImage img : images)
                dos.writeByte(img.getLabel());
        }
    }
}