package utilities;

import commons.BasePage;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class SortUtilts {
    public enum ColumnType { TEXT, DATE, AMOUNT }

    public static boolean isSorted(List<String> values, ColumnType type, boolean ascending) {
        Comparator<String> comparator = switch (type) {
            case TEXT -> String.CASE_INSENSITIVE_ORDER;
            case DATE -> Comparator.comparing(v -> LocalDateTime.parse(v.trim(),
                    DateTimeFormatter.ofPattern("MMM d, yyyy h:mm:ss a", Locale.ENGLISH)));
            case AMOUNT -> Comparator.comparing(v -> new BigDecimal(v.replaceAll("[^0-9.]", "")));
        };
        if (!ascending) comparator = comparator.reversed();
        for (int i = 0; i < values.size() - 1; i++) {
            if (comparator.compare(values.get(i), values.get(i + 1)) > 0) return false;
        }
        return true;
    }
}
