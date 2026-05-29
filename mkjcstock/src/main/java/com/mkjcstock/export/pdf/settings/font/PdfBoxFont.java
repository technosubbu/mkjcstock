package com.mkjcstock.export.pdf.settings.font;

import org.apache.pdfbox.pdmodel.font.PDFont;
import java.awt.Color;

public class PdfBoxFont {
    private final PDFont font;
    private final float size;
    private final Color color;

    public PdfBoxFont(PDFont font, float size, Color color) {
        this.font = font;
        this.size = size;
        this.color = color;
    }

    public PDFont getFont() { return font; }
    public float getSize() { return size; }
    public Color getColor() { return color; }
}
