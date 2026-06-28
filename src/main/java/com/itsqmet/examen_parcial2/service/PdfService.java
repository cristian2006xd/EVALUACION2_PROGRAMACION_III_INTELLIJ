package com.itsqmet.examen_parcial2.service;

import com.itsqmet.examen_parcial2.entity.Evento;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.List;

@Service
public class PdfService {
    public void exportarEventos(List<Evento> eventos, HttpServletResponse response) throws DocumentException, IOException {
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());
        document.open();

        document.add(new Paragraph("Reporte de Eventos TechEvent"));
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(4);
        table.addCell("Nombre Evento");
        table.addCell("Tipo");
        table.addCell("Fecha");
        table.addCell("Ponente");

        for (Evento e : eventos) {
            table.addCell(e.getNombre());
            table.addCell(e.getTipo());
            table.addCell(e.getFecha());
            table.addCell(e.getPonente().getNombre());
        }
        document.add(table);
        document.close();
    }
}