import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Locale;
import java.time.format.TextStyle;
import java.time.format.DateTimeFormatter;

public class FormatDate {

    public static String formatToFullText(LocalDateTime dateTime) {
        if (dateTime == null) return null;

        String month = dateTime.getMonth().getDisplayName(TextStyle.SHORT, Locale.FRENCH);
        return String.format("Le %d %s de l'an %d à %dh%dm et %ds", dateTime.getDayOfMonth(), month, dateTime.getYear(), dateTime.getHour(), dateTime.getMinute(), dateTime.getSecond());
    }

    public static String formatSimple(LocalDate date) {
        if (date == null) return null;
        String month = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ITALY);
        String year = String.valueOf(date.getYear());

        return String.format("%s %d %s", month, date.getDayOfMonth(), year.substring(2,year.length()));
    }

    public static String formatIso(LocalTime time) {
        if (time == null) return null;
        return LocalTime.parse(String.format("%d:%d:%d.00%d", time.getHour(), time.getMinute(), time.getSecond(), time.getNano())).toString();
    }
}   