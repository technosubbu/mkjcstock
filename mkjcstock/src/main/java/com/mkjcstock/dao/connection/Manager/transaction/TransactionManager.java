package com.mkjcstock.dao.connection.Manager.transaction;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class TransactionManager {

    private static final Logger log = LogManager.getLogger(TransactionManager.class);

    public static void begin(Connection con) throws SQLException {
        if (con != null) {
            con.setAutoCommit(false);
            log.info("Transaction started");
        }
    }

    public static void commit(Connection con) {
        try {
            if (con != null) {
                con.commit();
                log.info("Transaction committed");
            }
        } catch (SQLException e) {
            log.error("Commit failed", e);
        } finally {
            reset(con);
        }
    }

    public static void rollback(Connection con) {
        try {
            if (con != null) {
                con.rollback();
                log.warn("Transaction rolled back");
            }
        } catch (SQLException e) {
            log.error("Rollback failed", e);
        } finally {
            reset(con);
        }
    }

    public static void reset(Connection con) {
        try {
            if (con != null && !con.getAutoCommit()) {
                con.setAutoCommit(true);
                log.info("Auto-commit reset");
            }
        } catch (SQLException e) {
            log.error("Failed to reset auto-commit", e);
        }
    }

    public static void end(Connection con) {
        reset(con);
    }
}