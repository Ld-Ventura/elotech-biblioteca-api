package com.teste.elotech.modulos.comum.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StringUtils {

    private static final String DATE_PATTERN = "dd/MM/yyyy";
    private static final String DATE_TIME_PATTERN = "dd/MM/yyyy HH:mm";


    public static String localDateToString(LocalDate date) {
        if (date != null) {
            return date.format(DateTimeFormatter.ofPattern(DATE_PATTERN));
        }
        return "---";
    }

    public static String localDateTimeToString(LocalDateTime date) {
        if (date != null) {
            return date.format(DateTimeFormatter.ofPattern(DATE_TIME_PATTERN));
        }
        return "---";
    }
}
