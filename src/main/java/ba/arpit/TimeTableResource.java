package ba.arpit;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.StreamingOutput;

@Path("/timetable")
public class TimeTableResource {

    @Inject
    TimeTablePdfService pdfService;

    @GET
    @Path("/{id}/pdf")
    @Produces("application/pdf")
    public Response getTimeTablePdf(@PathParam("id") Long id) {
        TimeTable timeTable = TimeTable.findById(id);
        if (timeTable == null) {
            throw new NotFoundException("TimeTable not found with id: " + id);
        }

        byte[] pdfBytes = pdfService.generateTimeTablePdf(timeTable);

        return Response.ok(pdfBytes)
                .header("Content-Disposition", "inline; filename=\"timetable-" + id + ".pdf\"")
                .build();
    }

    @GET
    @Path("/pdf-stream/all")
    @Produces("application/pdf")
    public Response getAllTimeTablesPdfStream() {
        return Response.ok((StreamingOutput) output -> {
            try {
                pdfService.writeAllTimeTablesPdf(output);
            } catch (Exception e) {
                throw new RuntimeException("Failed to generate all TimeTables PDF", e);
            }
        }).header("Content-Disposition", "inline; filename=\"all-timetables.pdf\"").build();
    }

}
