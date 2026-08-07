package com.mkjcstock.utility.nullables;

public final class CommonUtils {

    private CommonUtils() {}

    public static boolean hasValue(String value) {
        return value != null && !value.isBlank();
    }
}