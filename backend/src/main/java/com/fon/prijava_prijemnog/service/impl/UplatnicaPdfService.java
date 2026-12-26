package com.fon.prijava_prijemnog.service.impl;

import com.fon.prijava_prijemnog.dto.PrijavaDTO;
import com.fon.prijava_prijemnog.dto.StavkaPrijaveDTO;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class UplatnicaPdfService {

    private static final Color PLAVA = new Color(0x34, 0x98, 0xdb);
    private static final Color TAMNA = new Color(0x2c, 0x3e, 0x50);
    private static final Color SIVA = new Color(0x7f, 0x8c, 0x8d);

    public byte[] generisiUplatnicu(PrijavaDTO prijava) {
        try {
            Document document = new Document(PageSize.A4, 40, 40, 50, 50);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter.getInstance(document, baos);
            document.open();

            Font naslovFont = new Font(Font.HELVETICA, 16, Font.BOLD, TAMNA);
            Font podnaslovFont = new Font(Font.HELVETICA, 12, Font.BOLD, TAMNA);
            Font labelaFont = new Font(Font.HELVETICA, 11, Font.BOLD);
            Font tekstFont = new Font(Font.HELVETICA, 11, Font.NORMAL);
            Font zaglavljeFont = new Font(Font.HELVETICA, 10, Font.BOLD, Color.WHITE);
            Font sitnoFont = new Font(Font.HELVETICA, 8, Font.ITALIC, SIVA);

            Paragraph naslov = new Paragraph("UPLATNICA - PROBNI PRIJEMNI ISPIT", naslovFont);
            naslov.setAlignment(Element.ALIGN_CENTER);
            naslov.setSpacingAfter(4);
            document.add(naslov);

            Paragraph podnaslov = new Paragraph("Fakultet organizacionih nauka", tekstFont);
            podnaslov.setAlignment(Element.ALIGN_CENTER);
            podnaslov.setSpacingAfter(20);
            document.add(podnaslov);

            String imeKandidata = prijava.getKorisnikDTO() != null
                    ? prijava.getKorisnikDTO().getIme() + " " + prijava.getKorisnikDTO().getPrezime()
                    : "";
            String datumPrijave = prijava.getDatumPrijave() != null
                    ? prijava.getDatumPrijave().format(DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm"))
                    : "";

            PdfPTable info = new PdfPTable(2);
            info.setWidthPercentage(100);
            info.setWidths(new float[]{1.3f, 2f});
            info.setSpacingAfter(20);
            dodajRedBezOkvira(info, "Kandidat:", imeKandidata, labelaFont, tekstFont);
            dodajRedBezOkvira(info, "Broj prijave:", String.valueOf(prijava.getPrijavaId()), labelaFont, tekstFont);
            dodajRedBezOkvira(info, "Datum prijave:", datumPrijave, labelaFont, tekstFont);
            dodajRedBezOkvira(info, "Ukupan iznos za uplatu:", prijava.getUkupnaCena() + " RSD", labelaFont, podnaslovFont);
            document.add(info);

            if (prijava.getStavkeDTO() != null && !prijava.getStavkeDTO().isEmpty()) {
                Paragraph naslovTabele = new Paragraph("Prijavljeni termini", podnaslovFont);
                naslovTabele.setSpacingAfter(8);
                document.add(naslovTabele);

                PdfPTable tabela = new PdfPTable(new float[]{2.2f, 1.3f, 1.1f, 2.6f, 1.3f});
                tabela.setWidthPercentage(100);
                tabela.setSpacingAfter(20);

                dodajZaglavlje(tabela, "Vrsta ispita", zaglavljeFont);
                dodajZaglavlje(tabela, "Datum", zaglavljeFont);
                dodajZaglavlje(tabela, "Vreme", zaglavljeFont);
                dodajZaglavlje(tabela, "Adresa", zaglavljeFont);
                dodajZaglavlje(tabela, "Cena", zaglavljeFont);

                for (StavkaPrijaveDTO s : prijava.getStavkeDTO()) {
                    if (s.getTerminDTO() == null) {
                        continue;
                    }
                    dodajCeliju(tabela, String.valueOf(s.getTerminDTO().getVrstaIspita()), tekstFont);
                    dodajCeliju(tabela, String.valueOf(s.getTerminDTO().getDatum()), tekstFont);
                    dodajCeliju(tabela, String.valueOf(s.getTerminDTO().getVremePocetka()), tekstFont);
                    dodajCeliju(tabela, String.valueOf(s.getTerminDTO().getAdresa()), tekstFont);
                    dodajCeliju(tabela, s.getCena() + " RSD", tekstFont);
                }
                document.add(tabela);
            }

            Paragraph napomena = new Paragraph(
                    "Molimo Vas da izvrsite uplatu kako bi Vasa prijava bila potvrdjena. "
                            + "Nakon evidentiranja uplate, status prijave ce biti azuriran.", tekstFont);
            napomena.setSpacingAfter(30);
            document.add(napomena);

            Paragraph footer = new Paragraph("Dokument je generisan automatski.", sitnoFont);
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            return baos.toByteArray();
        } catch (DocumentException e) {
            throw new RuntimeException("Greska prilikom generisanja PDF uplatnice: " + e.getMessage(), e);
        }
    }

    private void dodajRedBezOkvira(PdfPTable table, String labela, String vrednost, Font labelaFont, Font vrednostFont) {
        PdfPCell c1 = new PdfPCell(new Phrase(labela, labelaFont));
        c1.setBorder(Rectangle.NO_BORDER);
        c1.setPaddingBottom(6);
        PdfPCell c2 = new PdfPCell(new Phrase(vrednost, vrednostFont));
        c2.setBorder(Rectangle.NO_BORDER);
        c2.setPaddingBottom(6);
        table.addCell(c1);
        table.addCell(c2);
    }

    private void dodajZaglavlje(PdfPTable table, String tekst, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(tekst, font));
        cell.setBackgroundColor(PLAVA);
        cell.setPadding(6);
        table.addCell(cell);
    }

    private void dodajCeliju(PdfPTable table, String tekst, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(tekst, font));
        cell.setPadding(6);
        table.addCell(cell);
    }
}
