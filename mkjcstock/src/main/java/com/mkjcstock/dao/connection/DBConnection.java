package com.mkjcstock.dao.connection;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mysql.cj.jdbc.MysqlDataSource; // for MySql
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;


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
	public static synchronized void shutdown() {

    if (dataSource != null && !dataSource.isClosed()) {

        log.info("Closing HikariCP...");

        dataSource.close();

        log.info("HikariCP successfully closed");
    }
}

	public static void initialize() {
		  log.info("HikariCP initialization completed");
		
	}

	// =====================================
	// HIKARI CONNECTION POOL MONITORING
	// =====================================

	public static int getActiveConnections() {

	    HikariPoolMXBean pool = dataSource.getHikariPoolMXBean();

	    return pool != null ? pool.getActiveConnections() : 0;
	}

	public static int getIdleConnections() {

	    HikariPoolMXBean pool = dataSource.getHikariPoolMXBean();

	    return pool != null ? pool.getIdleConnections() : 0;
	}

	public static int getTotalConnections() {

	    HikariPoolMXBean pool = dataSource.getHikariPoolMXBean();

	    return pool != null ? pool.getTotalConnections() : 0;
	}

	public static int getWaitingThreads() {

	    HikariPoolMXBean pool = dataSource.getHikariPoolMXBean();

	    return pool != null ? pool.getThreadsAwaitingConnection() : 0;
	}

	public static int getMaximumConnections() {

	    return dataSource.getMaximumPoolSize();
	}



}
