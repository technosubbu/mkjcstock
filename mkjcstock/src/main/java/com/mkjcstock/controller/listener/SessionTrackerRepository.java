package com.mkjcstock.controller.listener;

import com.mkjcstock.dao.connection.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SessionTrackerRepository {

    private static final Logger log = LogManager.getLogger(SessionTrackerRepository.class);
    
    
    private final DBConnection dbConnection = new DBConnection(); 

    public void logSessionEvent(String jsessionId, String username, String actionType, String ip) {
        String sql = "INSERT INTO session_history (jsession_id, username, action_type, ip_address) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getconnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, jsessionId);
            ps.setString(2, username);
            ps.setString(3, actionType);
            ps.setString(4, ip);
            ps.executeUpdate();
            
        } catch (SQLException e) {
            log.error("Failed to insert session event into MySQL for ID: {}", jsessionId, e);
        }
    }

    public void logSessionTimeout(String jsessionId) {
        String selectSql = "SELECT username, ip_address FROM session_history WHERE jsession_id = ? ORDER BY timestamp DESC LIMIT 1";
        String insertSql = "INSERT INTO session_history (jsession_id, username, action_type, ip_address) VALUES (?, ?, 'TIMEOUT', ?)";
        
        try (Connection conn = dbConnection.getconnection();
             PreparedStatement selectPs = conn.prepareStatement(selectSql)) {
            
            selectPs.setString(1, jsessionId);
            try (ResultSet rs = selectPs.executeQuery()) {
                String username = null;
                String ip = null;
                
                if (rs.next()) {
                    username = rs.getString("username");
                    ip = rs.getString("ip_address");
                }
                
                try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
                    insertPs.setString(1, jsessionId);
                    insertPs.setString(2, username);
                    insertPs.setString(3, ip);
                    insertPs.executeUpdate();
                }
            }
        } catch (SQLException e) {
            log.error("Failed to log session timeout in MySQL for ID: {}", jsessionId, e);
        }
    }
}
