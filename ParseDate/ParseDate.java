import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        return stringDate == null ? null : LocalDateTime.parse(stringDate);
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        if (stringDate == null) return null;
        DateTimeFormatter formatter = new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("EEEE dd MMMM yyyy").toFormatter();
        return LocalDate.parse(stringDate, formatter);
    }

    public static LocalTime parseTimeFormat(String stringDate) {
        if (stringDate == null) return null;

        String[] stringDateSplited = stringDate.split("\\s+");
        int hours = Integer.valueOf(stringDateSplited[0]);
        int minutes = Integer.valueOf(stringDateSplited[5]);
        int seconds = Integer.valueOf(stringDateSplited[8]);
        if (stringDateSplited[4].startsWith("evening")) {
            if (hours < 12) hours += 12; 
        } else {
            if (hours > 12) hours -= 12;
        }
        
        return LocalTime.of(hours, minutes, seconds);
    }
}