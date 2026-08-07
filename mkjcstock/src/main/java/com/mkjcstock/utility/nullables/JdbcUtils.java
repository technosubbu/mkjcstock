package com.mkjcstock.utility.nullables;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class JdbcUtils {

    private JdbcUtils() {}

    public static String getString(ResultSet rs, String column) throws SQLException {
        String value = rs.getString(column);
        return value == null ? "" : value;
    }

    public static double getDouble(ResultSet rs, String column) throws SQLException {
        double value = rs.getDouble(column);
        return rs.wasNull() ? 0.0 : value;
    }
}
