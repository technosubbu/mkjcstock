package com.mkjcstock.dao.connection;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

//import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import com.mysql.cj.jdbc.MysqlDataSource; // for MySql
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

            
            try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("database.properties")) {
                if (input == null) {
                    throw new RuntimeException("db.properties file not found in classpath");
                }
                props.load(input);
            }

           // 1.  Instantiate the MySQL DataSource directly using the local Web-App classloader
           MysqlDataSource mysqlDS = new MysqlDataSource();
            mysqlDS.setURL(props.getProperty("db.url"));
            mysqlDS.setUser(props.getProperty("db.username"));
            mysqlDS.setPassword(props.getProperty("db.password"));
         
			
			/*
			 * SQLServerDataSource sqlServerDS = new SQLServerDataSource();
			 * 
			 * sqlServerDS.setURL(props.getProperty("db.url"));
			 * sqlServerDS.setUser(props.getProperty("db.username"));
			 * sqlServerDS.setPassword(props.getProperty("db.password"));
			 */
			 

            // 2. Configure Hikari using the instantiated DataSource instead of a driver string
            HikariConfig config = new HikariConfig();
            config.setDataSource(mysqlDS); //  Passes the pre-loaded driver object directly to Hikari

            // Pool configuration settings
            config.setMaximumPoolSize(Integer.parseInt(props.getProperty("db.pool.maxSize")));
            config.setMinimumIdle(Integer.parseInt(props.getProperty("db.pool.minIdle")));
            config.setConnectionTimeout(Long.parseLong(props.getProperty("db.pool.connectionTimeout")));
            config.setIdleTimeout(Long.parseLong(props.getProperty("db.pool.idleTimeout")));
            config.setMaxLifetime(Long.parseLong(props.getProperty("db.pool.maxLifetime")));
            config.setPoolName(props.getProperty("db.pool.poolName"));

            ds = new HikariDataSource(config);
            log.info("HikariCP initialized using MysqlDataSource successfully.");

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
