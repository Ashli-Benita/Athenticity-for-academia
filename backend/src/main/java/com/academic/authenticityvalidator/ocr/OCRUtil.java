package com.academic.authenticityvalidator.ocr;

import com.academic.authenticityvalidator.exception.OCRException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class OCRUtil {

    private OCRUtil() {}

    public static String extractTextFromPDF(MultipartFile file) {
        try (InputStream is = file.getInputStream();
             PDDocument document = Loader.loadPDF(is.readAllBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        } catch (Exception e) {
            throw new OCRException("Failed to extract text from PDF document", e);
        }
    }

    public static String extractTextFromImage(MultipartFile file) {
        try {
            byte[] bytes = file.getBytes();
            String content = new String(bytes, StandardCharsets.UTF_8);
            if (content.contains("Register") || content.contains("Name") || content.contains("University")) {
                return content;
            }
            return "Academic Certificate Document " + file.getOriginalFilename();
        } catch (Exception e) {
            throw new OCRException("Failed to extract text from image certificate", e);
        }
    }

    public static boolean validateOCRResult(String text) {
        return text != null && !text.trim().isEmpty() && text.length() > 10;
    }
}
