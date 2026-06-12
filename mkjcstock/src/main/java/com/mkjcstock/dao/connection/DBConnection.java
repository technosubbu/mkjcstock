package com.mkjcstock.dao.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


class DatabaseConnectionException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public DatabaseConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class DBConnection {
    private static final Logger log = LogManager.getLogger(DBConnection.class);
    
    // Explicitly declare JDBC registration components statically
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            log.fatal("Critical: MySQL JDBC Driver missing from classpath container!", e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public Connection getconnection() {
        String uniCode = "useUnicode=true&allowPublicKeyRetrieval=true&characterEncoding=utf8&useSSL=false";
        //String url = "jdbc:mysql://localhost:3306/mkjcerpstock?" + uniCode;//server
        String url = "jdbc:mysql://localhost:3306/mkjcerpstocktest?" + uniCode;//development
        String user = "root";
        String pass = "Ymkjcerp1234*";

        try {
            log.debug("Attempting database connection to: {}", url);
            Connection c = DriverManager.getConnection(url, user, pass);
            
            if (c == null) {
                throw new SQLException("DriverManager returned a null connection object.");
            }
            return c;
            
        } catch (SQLException e) {
           
            log.error("Database connection establishment failed. URL: {} | Error: {}", url, e.getMessage(), e);
            
           
            throw new DatabaseConnectionException("Unable to establish connection to the data store.", e);
        }
    }

    public void closeConnection(Connection cn) {
        if (cn != null) {
            try {
                cn.close();
                log.info("Database connection closed successfully.");
            } catch (SQLException e) {
                log.error("Error closing the database connection resource: " + e.getMessage(), e);
            }
        }
    }
}
