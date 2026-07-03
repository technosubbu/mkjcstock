package com.mkjcstock.utility.amount.scitonormal;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class NumberUtil {
	 private NumberUtil() {
	    }

	 public static String toIndianFormat(BigDecimal value) {
		 if (value == null) return "";
		    // Force 2 decimal places and handle rounding if necessary
		    BigDecimal scaledValue = value.setScale(2, RoundingMode.HALF_UP);
		    String plainString = scaledValue.toPlainString();
		    
		    // Split into integer and fractional parts
		    int dotIndex = plainString.indexOf('.');
		    String intPart = plainString.substring(0, dotIndex);
		    String decimalPart = plainString.substring(dotIndex); 

		    StringBuilder sbInputReverse = new StringBuilder(intPart).reverse();
		    StringBuilder output = new StringBuilder();
		    int len = sbInputReverse.length();

		    for (int i = 0; i < len; i++) {
		        output.append(sbInputReverse.charAt(i));
		        
		        if (i == 2 && i < len - 1) {
		            output.append(",");
		        } 
		        else if (i > 2 && (i - 2) % 2 == 0 && i < len - 1) {
		            output.append(",");
		        }
		    }
		    return output.reverse().toString() + decimalPart;
		}
	 
	 public static String toRsString(BigDecimal value) {
		    if (value == null) {
		        return "Rs.0.00"; 
		    }
		    return "Rs." + toIndianFormat(value);
		}
	 
}
	

