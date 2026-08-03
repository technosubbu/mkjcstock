package com.mkjcstock.utility.date.dateconversion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateConverter {

    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter OUTPUT_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    // Your specific fallback value for null or invalid dates
    private static final String DEFAULT_VALUE = "11-11-1111"; 

    public static String convertDateFormat(String inputDate) {
        // Handle null, empty, or whitespace-only inputs safely
        if (inputDate == null || inputDate.trim().isEmpty()) {
            return DEFAULT_VALUE;
        }
        
        try {
            LocalDate date = LocalDate.parse(inputDate, INPUT_FORMATTER);
            return date.format(OUTPUT_FORMATTER);
        } catch (DateTimeParseException e) {
            // Silently handle poorly formatted strings by returning the default value
            return DEFAULT_VALUE;
        }
    }
}
