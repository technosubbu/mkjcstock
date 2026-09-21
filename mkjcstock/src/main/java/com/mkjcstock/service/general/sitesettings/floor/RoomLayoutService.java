package com.mkjcstock.service.general.sitesettings.floor;

import java.sql.Connection;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.general.sitesettings.RoomLayoutDAO;


public class RoomLayoutService {

    private static final Logger log =
            LogManager.getLogger(RoomLayoutService.class);

    private final RoomLayoutDAO dao =
            new RoomLayoutDAO();

    public List<FloorSettingsBean> getRoomLayouts(
            String bloid,
            String floid,
            String status) {

        Connection con = null;

        try {

            con = new DBConnection().getconnection();
            return dao.getRoomLayouts(
                    con,bloid,floid,status);
        } catch (Exception e) {
            log.error(
                "Error loading room layouts",
                e
            );
            return null;
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (Exception e) {
                    log.error(
                        "Error closing connection",
                        e
                    );
                }
            }
        }
    }
}