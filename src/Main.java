import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;

import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String inputFile = "C:\\Users\\LENOVO\\Downloads\\firstproject\\pdfExtractor\\PdfExtractor\\src\\JavaProgrammingForBeginners-CourseBook.pdf";
        String outputFile = "extracted.pdf";
        int[] pagesToExtract = {2, 3, 4};

        try (PDDocument document = Loader.loadPDF(new File(inputFile));
             PDDocument outputDoc = new PDDocument()) {

            for (int pageNum : pagesToExtract) {
                if (pageNum > 0 && pageNum <= document.getNumberOfPages()) {
                    PDPage page = document.getPage(pageNum - 1);
                    outputDoc.addPage(page);
                }
            }

            outputDoc.save(outputFile);
            System.out.println("Created: " + outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
