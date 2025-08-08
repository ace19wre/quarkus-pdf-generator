package ba.arpit;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.time.DayOfWeek;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@ApplicationScoped
public class TimeTablePdfService {

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.charAt(0) + s.substring(1).toLowerCase();
    }

    private void addTimeTableToDocument(Document document, TimeTable tt,
                                        Font titleFont, Font headerFont, Font normalFont) throws DocumentException {
        // Timetable title and info
        Paragraph title = new Paragraph("TimeTable Details - " + tt.id, titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("Year: " + tt.year, normalFont));
        document.add(new Paragraph("Description: " + tt.description, normalFont));
        document.add(new Paragraph("Division: " + tt.division, normalFont));
        document.add(Chunk.NEWLINE);

        Set<Period> periods = (tt.periodSet != null) ? tt.periodSet : Collections.emptySet();

        List<DayOfWeek> dayOrder = Arrays.asList(
                DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
                DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY);

        List<DayOfWeek> uniqueDays = dayOrder.stream()
                .filter(d -> periods.stream().anyMatch(p -> d.equals(p.day)))
                .collect(Collectors.toList());

        List<String> uniqueTimes = periods.stream()
                .map(p -> p.time)
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        if (uniqueDays.isEmpty() || uniqueTimes.isEmpty()) {
            document.add(new Paragraph("No period data available for this timetable.", normalFont));
            return;
        }
        
        Map<AbstractMap.SimpleEntry<DayOfWeek, String>, List<Period>> periodMap = periods.stream()
                .filter(p -> p.day != null && p.time != null)
                .collect(Collectors.groupingBy(p -> new AbstractMap.SimpleEntry<>(p.day, p.time)));

        int columns = uniqueTimes.size() + 1;

        PdfPTable table = new PdfPTable(columns);
        table.setWidthPercentage(100);
        float[] colWidths = new float[columns];
        colWidths[0] = 2f;
        for (int i = 1; i < columns; i++) {
            colWidths[i] = 1.5f;
        }
        table.setWidths(colWidths);

        PdfPCell dayHeaderCell = new PdfPCell(new Phrase("Day \\ Time", headerFont));
        dayHeaderCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(dayHeaderCell);

        for (String time : uniqueTimes) {
            PdfPCell timeCell = new PdfPCell(new Phrase(time, headerFont));
            timeCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(timeCell);
        }

        for (DayOfWeek day : uniqueDays) {
            String dayName = capitalize(day.name());
            PdfPCell dayCell = new PdfPCell(new Phrase(dayName, headerFont));
            dayCell.setHorizontalAlignment(Element.ALIGN_LEFT);
            table.addCell(dayCell);

            for (String time : uniqueTimes) {
                List<Period> periodList = periodMap.get(new AbstractMap.SimpleEntry<>(day, time));

                String cellText = "";
                if (periodList != null && !periodList.isEmpty()) {
                    cellText = periodList.stream()
                            .map(p -> p.subject + (p.room != null && !p.room.isEmpty() ? " (" + p.room + ")" : ""))
                            .collect(Collectors.joining(", "));
                }

                PdfPCell cell = new PdfPCell(new Phrase(cellText, normalFont));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }
        }

        document.add(table);
    }

    // Single timetable PDF as bytes
    public byte[] generateTimeTablePdf(TimeTable timeTable) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, baos);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

            addTimeTableToDocument(document, timeTable, titleFont, headerFont, normalFont);

            document.close();
            return baos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate TimeTable PDF", e);
        }
    }

    // All timetables PDF streamed to output
    public void writeAllTimeTablesPdf(OutputStream output) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, output);
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

        List<TimeTable> timetables = TimeTable.listAll();

        if (timetables.isEmpty()) {
            document.add(new Paragraph("No TimeTables found.", normalFont));
        } else {
            boolean firstTimetable = true;
            for (TimeTable tt : timetables) {
                if (!firstTimetable) {
                    document.newPage();
                } else {
                    firstTimetable = false;
                }

                addTimeTableToDocument(document, tt, titleFont, headerFont, normalFont);
            }
        }

        document.close();
    }
}

