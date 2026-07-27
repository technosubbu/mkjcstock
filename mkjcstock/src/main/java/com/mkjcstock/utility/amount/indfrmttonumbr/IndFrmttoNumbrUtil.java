package com.mkjcstock.utility.amount.indfrmttonumbr;

import java.text.NumberFormat;
import java.util.Locale;

public class IndFrmttoNumbrUtil {
	 private IndFrmttoNumbrUtil() {
	    }

	 public static String parseStrictIndianAmount(String totalamount) {
		    if (totalamount == null) {
		        throw new IllegalArgumentException("Enter numbers only");
		    }
		    // Regular expression: Allows numbers, commas, and one optional decimal point
		    String regex = "^[0-9,]+(\\.[0-9]+)?$";
		    if (!totalamount.trim().matches(regex)) {
		        throw new IllegalArgumentException("Enter numbers only");
		    }
		    try {
		        NumberFormat format = NumberFormat.getInstance(new Locale("en", "IN"));
		        double finalamtvalue=format.parse(totalamount.trim()).doubleValue();
		        String beanValue=String.valueOf(finalamtvalue);
		        return beanValue;
		    } catch (java.text.ParseException e) {
		        throw new IllegalArgumentException("Enter numbers only");
		    }
		}
	
}
