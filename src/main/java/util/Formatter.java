package util;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.text.DecimalFormat;

public class Formatter {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static final DecimalFormat NUMBER_FORMATTER =
            new DecimalFormat("#,###");

    public static String formatDate(String isoDate) {
        if (isoDate == null || isoDate.isEmpty()) return "N/A";
        try {
            OffsetDateTime date = OffsetDateTime.parse(isoDate);
            return DATE_FORMATTER.format(date);
        } catch (Exception e) {
            return isoDate;
        }
    }

    public static String formatNumber(int number) {
        return NUMBER_FORMATTER.format(number);
    }
}
