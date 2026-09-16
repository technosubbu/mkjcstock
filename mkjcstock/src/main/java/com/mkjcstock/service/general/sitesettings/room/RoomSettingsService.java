package com.mkjcstock.service.general.sitesettings.room;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.calendar.CalendarBean;
import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.sitesettings.RoomSettingsDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class RoomSettingsService {
	
	final static Logger log = LogManager.getLogger(RoomSettingsService.class);
	RoomSettingsDao bd;

public RoomSettingsService(){
	bd=new RoomSettingsDao();
}

public RoomSettingsBean createNewRoom(RoomSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getRoomnumber() == null || bb.getRoomnumber().isEmpty()) {
            log.error("Error: Room Number name cannot be null or empty."); 
            return null;
        }
        String roomnumber = bb.getRoomnumber();
        String bloid=bb.getBloid();
        String floid=bb.getFloid();
        String rpid=bb.getRpid();
        if (isRoomNumberAvailable(roomnumber,bloid,floid,rpid)) {
            log.error("Warning: Base class '" + roomnumber + "' already exists.");
            return null; 
        }
        
        RoomSettingsBean createdBean = bd.createRoomNumber(bb);
        log.info("Info: Successfully created base class: " + createdBean.getRoompurpose()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        return null; 
    }
}

public boolean isRoomNumberAvailable(String roomnumber,String bloid,String floid,String rpid) {
    
    if (roomnumber == null || roomnumber.isEmpty() || bloid==null || bloid.isEmpty() 
    		|| floid == null || floid.isEmpty() || rpid==null || rpid.isEmpty()) {

        log.error("Warning: Attempted to check existence with null or empty base class name."); 
        return false;
    }
    try {
    	RoomSettingsBean b = bd.getRoomNumber(roomnumber,bloid,floid,rpid);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + roomnumber + "': " + e.getMessage());       
        return false; 
    }
}

public List<RoomSettingsBean> getRoomNumberList(RoomSettingsBean bbean)
{
	return bd.getAllRoomNumberlist(bbean);
}

public List<RoomSettingsBean> getRoomNumberPurposelist(RoomSettingsBean bbean)
{
	return bd.getRoomNumberPurposelist(bbean);
}

public List<RoomSettingsBean> getCabinNameDetailslist(RoomSettingsBean bbean)
{
	return bd.getCabinNameDetailslist(bbean);
}

public List<RoomSettingsBean> getRoomNumberforCabinNameDetailslist(RoomSettingsBean bbean)
{
	return bd.getRoomNumberforCabinNameDetailslist(bbean);
}

public List<RoomSettingsBean> getRoomNumberDetail(String romid)
{
	RoomSettingsBean sb=new RoomSettingsBean();
	sb.setRomid(romid);
	return bd.getAllRoomNumberlist(sb);
}

public boolean updateRoomNumber(RoomSettingsBean bb) {
	boolean updateResult = false;
    try {
        updateResult = bd.updateRoomNumber(bb);

        if (updateResult) {
            log.info("Service layer: Room Number details for updated successfully.");
        } else {
            log.warn("Service layer: Room Number with id '" + bb.getRomid() + "' not found for update.");
            log.error("Room number with ID " + bb.getRomid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Room Number name " + bb.getRomid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Room Number: " + bb.getRomid(), sqlEx);
                log.error("A Room Number with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Room Number update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Room Number update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Room Number for class id: " + bb.getRomid(), ex);
    }
    return updateResult;
}
//Delete Department Details
public boolean deleteRoomNumber(RoomSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String romid = bbean.getRomid();
    
    // Handle null or empty input string
    if (romid == null || romid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Room Number with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = romid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        RoomSettingsBean currentDeleteBean = new RoomSettingsBean();
        currentDeleteBean.setRomid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteRoomNumber(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for room Number ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete room number with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public List<RoomSettingsBean> getRoomList()
{
	RoomSettingsBean sb=new RoomSettingsBean();
	return bd.getAllRoomNumberlist(sb);
}

}