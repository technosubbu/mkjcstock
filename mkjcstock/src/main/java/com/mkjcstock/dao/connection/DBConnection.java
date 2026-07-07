package com.mkjcstock.dao.connection;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

class DatabaseConnectionException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DatabaseConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class DBConnection {

    private static final Logger log = LogManager.getLogger(DBConnection.class);
    private static final HikariDataSource dataSource;

    static {

        HikariDataSource ds = null;

        try {
            Properties props = new Properties();

            // Load db.properties from classpath
            InputStream input = DBConnection.class
                    .getClassLoader()
                    .getResourceAsStream("database.properties");

            if (input == null) {
                throw new RuntimeException("db.properties file not found in classpath");
            }

            props.load(input);

            // Load driver
            Class.forName(props.getProperty("db.driver"));

            HikariConfig config = new HikariConfig();

            config.setJdbcUrl(props.getProperty("db.url"));
            config.setUsername(props.getProperty("db.username"));
            config.setPassword(props.getProperty("db.password"));

            // Pool config
            config.setMaximumPoolSize(Integer.parseInt(props.getProperty("db.pool.maxSize")));
            config.setMinimumIdle(Integer.parseInt(props.getProperty("db.pool.minIdle")));
            config.setConnectionTimeout(Long.parseLong(props.getProperty("db.pool.connectionTimeout")));
            config.setIdleTimeout(Long.parseLong(props.getProperty("db.pool.idleTimeout")));
            config.setMaxLifetime(Long.parseLong(props.getProperty("db.pool.maxLifetime")));
            config.setPoolName(props.getProperty("db.pool.poolName"));

            ds = new HikariDataSource(config);

            log.info("HikariCP initialized using db.properties successfully.");

        } catch (Exception e) {
            log.fatal("Failed to initialize DataSource from properties file", e);
            throw new ExceptionInInitializerError(e);
        }

        dataSource = ds;
    }

    public Connection getconnection() {
        try {
            Connection con = dataSource.getConnection();

            if (con == null) {
                throw new SQLException("Hikari returned null connection");
            }

            return con;

        } catch (SQLException e) {
            log.error("Error getting connection from pool", e);
            throw new DatabaseConnectionException("Unable to fetch DB connection", e);
        }
    }

    public void closeConnection(Connection cn) {
        if (cn != null) {
            try {
                cn.close(); // returns to pool
                log.info("Connection returned to pool");
            } catch (SQLException e) {
                log.error("Error closing connection", e);
            }
        }
    }

    public static void shutdown() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            log.info("Hikari DataSource shut down");
        }
    }
}