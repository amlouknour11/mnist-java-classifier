package miniproject;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import java.io.*;
import java.util.*;

public class ExcelDataSource extends DataSource {

    public ExcelDataSource(String path) { super(path); }

    @Override
    public List<MnistImage> readData() throws Exception {
        List<MnistImage> images = new ArrayList<>();
        try (XSSFWorkbook wb = new XSSFWorkbook(new FileInputStream(path))) {
            Sheet sheet = wb.getSheetAt(0);
            boolean firstRow = true;
            for (Row row : sheet) {
                if (firstRow) { firstRow = false; continue; } // skip header
                int[] pixels = new int[784];
                for (int i = 0; i < 784; i++)
                    pixels[i] = (int) row.getCell(i).getNumericCellValue();
                int label = (int) row.getCell(784).getNumericCellValue();
                images.add(new MnistImage(pixels, label));
            }
        }
        return images;
    }

    @Override
    public void writeData(List<MnistImage> images) throws Exception {
        try (XSSFWorkbook wb = new XSSFWorkbook()) {
            XSSFSheet sheet = wb.createSheet("MNIST");

            // Couleurs pour mise en forme conditionnelle
            XSSFCellStyle styleVert = wb.createCellStyle();
            styleVert.setFillForegroundColor(new XSSFColor(new byte[]{(byte)0, (byte)176, (byte)80}, null));
            styleVert.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            XSSFCellStyle styleOrange = wb.createCellStyle();
            styleOrange.setFillForegroundColor(new XSSFColor(new byte[]{(byte)255, (byte)153, (byte)0}, null));
            styleOrange.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // Ligne d'en-tête
            Row header = sheet.createRow(0);
            for (int i = 0; i < 784; i++)
                header.createCell(i).setCellValue("Pixel_" + (i + 1));
            header.createCell(784).setCellValue("Label");

            // Données
            int rowIdx = 1;
            for (MnistImage img : images) {
                Row row = sheet.createRow(rowIdx++);
                int[] pixels = img.getPixels();
                for (int i = 0; i < 784; i++)
                    row.createCell(i).setCellValue(pixels[i]);

                Cell labelCell = row.createCell(784);
                labelCell.setCellValue(img.getLabel());

                // Mise en forme conditionnelle sur la cellule Label
                if (img.getLabel() == 3)
                    labelCell.setCellStyle(styleVert);
                else if (img.getLabel() == 5)
                    labelCell.setCellStyle(styleOrange);
            }

            try (FileOutputStream fos = new FileOutputStream(path)) {
                wb.write(fos);
            }
        }
    }
}