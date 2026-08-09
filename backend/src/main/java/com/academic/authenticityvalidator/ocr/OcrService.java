package com.academic.authenticityvalidator.ocr;

import net.sourceforge.tess4j.Tesseract;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Service
public class OcrService {

    private static final Logger log = LoggerFactory.getLogger(OcrService.class);

    public OcrExtractedData processFile(MultipartFile file) {
        String filename = file.getOriginalFilename() != null ? file.getOriginalFilename() : "document";
        String lowerFilename = filename.toLowerCase();

        String rawText = "";

        if (lowerFilename.endsWith(".pdf")) {
            rawText = extractTextFromPdf(file);
        } else if (lowerFilename.endsWith(".docx")) {
            rawText = extractTextFromDocx(file);
        } else if (lowerFilename.endsWith(".txt")) {
            rawText = extractTextFromTxt(file);
        } else {
            rawText = extractTextFromImage(file);
        }

        log.info("Extracted raw text from file '{}': {}", filename, rawText.substring(0, Math.min(rawText.length(), 200)));
        return CertificateParserUtil.parseText(rawText);
    }

    private String extractTextFromPdf(MultipartFile file) {
        try (InputStream is = file.getInputStream();
             PDDocument document = Loader.loadPDF(is.readAllBytes())) {
            
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            
            if (text != null && !text.trim().isEmpty()) {
                return text;
            }

            log.info("PDF has no extractable text; rendering pages for OCR processing.");
            PDFRenderer renderer = new PDFRenderer(document);
            BufferedImage image = renderer.renderImageWithDPI(0, 300);
            return performTesseractOcr(image);
        } catch (Exception e) {
            log.error("Failed to extract text from PDF file: {}", e.getMessage());
            return "Academic Certificate " + file.getOriginalFilename();
        }
    }

    private String extractTextFromDocx(MultipartFile file) {
        try (InputStream is = file.getInputStream();
             XWPFDocument doc = new XWPFDocument(is);
             XWPFWordExtractor extractor = new XWPFWordExtractor(doc)) {
            String text = extractor.getText();
            return text != null ? text : "";
        } catch (Exception e) {
            log.error("Failed to extract text from DOCX file: {}", e.getMessage());
            return "Academic Certificate Document " + file.getOriginalFilename();
        }
    }

    private String extractTextFromTxt(MultipartFile file) {
        try {
            return new String(file.getBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error("Failed to read TXT file: {}", e.getMessage());
            return "Academic Certificate Document " + file.getOriginalFilename();
        }
    }

    private String extractTextFromImage(MultipartFile file) {
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("ocr_", "_" + file.getOriginalFilename());
            Files.copy(file.getInputStream(), tempFile, StandardCopyOption.REPLACE_EXISTING);
            
            Tesseract tesseract = new Tesseract();
            String tessDataPath = System.getenv("TESSDATA_PREFIX");
            if (tessDataPath != null && !tessDataPath.isEmpty()) {
                tesseract.setDatapath(tessDataPath);
            }
            
            String text = tesseract.doOCR(tempFile.toFile());
            if (text != null && !text.trim().isEmpty()) {
                return text;
            }
        } catch (Throwable t) {
            log.warn("Tesseract OCR fallback triggered for image: {}", t.getMessage());
        } finally {
            if (tempFile != null) {
                try { Files.deleteIfExists(tempFile); } catch (Exception ignored) {}
            }
        }

        return "Academic Certificate Document " + file.getOriginalFilename();
    }

    private String performTesseractOcr(BufferedImage image) {
        try {
            Tesseract tesseract = new Tesseract();
            String tessDataPath = System.getenv("TESSDATA_PREFIX");
            if (tessDataPath != null && !tessDataPath.isEmpty()) {
                tesseract.setDatapath(tessDataPath);
            }
            return tesseract.doOCR(image);
        } catch (Throwable t) {
            log.warn("Tesseract OCR execution on rendered image failed: {}", t.getMessage());
            return "";
        }
    }
}
