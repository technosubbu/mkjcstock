package com.mkjcstock.dao.connection.basedao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mkjcstock.dao.connection.DBConnection;

public abstract class BaseDAO {

    private final DBConnection db = new DBConnection();

    protected Connection getConnection() {
        return db.getconnection();
    }

    protected void close(Connection con) {
        db.closeConnection(con);
    }

    // ================= ADD THESE OVERLOADS =================

    protected void close(ResultSet rs) {
        try {
            if (rs != null) rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void close(PreparedStatement ps) {
        try {
            if (ps != null) ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void close(Statement st) {
        try {
            if (st != null) st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}