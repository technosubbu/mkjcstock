
package com.mkjcstock.utility.amount.getamtnumbers;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetNumbersFrmtParser {
	final static Logger log = LogManager.getLogger(GetNumbersFrmtParser.class);
    
    private static final Pattern NUMBER_PATTERN = Pattern.compile("[0-9,]+(\\.[0-9]+)?");

    public static String extractAndParseAmount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter numbers only");
        }

        // Clean input by removing spaces (handles "Rs. 560" or "Rs.560")
        String cleanInput = input.trim().replaceAll("\\s+", "");

        // Match only the numeric part (including commas and decimal)
        Matcher matcher = NUMBER_PATTERN.matcher(cleanInput);

        if (matcher.find()) {
            String extractedNumber = matcher.group();
            
            try {
                NumberFormat format = NumberFormat.getInstance(new Locale("en", "IN"));
                double value=format.parse(extractedNumber).doubleValue();
                String amtValue=String.valueOf(value);
                return amtValue;
            } catch (ParseException e) {
            	log.info("Enter numbers only");
                throw new IllegalArgumentException("Enter numbers only");
            }
        } else {
            
        	log.info("Enter number format only");
        	throw new IllegalArgumentException("Enter numbers only");
            
        }
    }

   }

