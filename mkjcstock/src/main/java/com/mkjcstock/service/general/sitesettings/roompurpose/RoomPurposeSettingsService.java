package com.mkjcstock.service.general.sitesettings.roompurpose;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.room.RoomSettingsBean;
import com.mkjcstock.dao.general.sitesettings.RoomPurposeSettingsDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class RoomPurposeSettingsService {
	
	final static Logger log = LogManager.getLogger(RoomPurposeSettingsService.class);
	RoomPurposeSettingsDao bd;

public RoomPurposeSettingsService(){
	bd=new RoomPurposeSettingsDao();
}

public RoomSettingsBean createNewRoomPurpose(RoomSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getRoompurpose() == null || bb.getRoompurpose().isEmpty()) {
            log.error("Error: Floor name cannot be null or empty."); 
            return null;
        }

        String roompurpose = bb.getRoompurpose();
        if (isRoomPurposeAvailable(roompurpose)) {
            log.error("Warning: Base class '" + roompurpose + "' already exists.");
            return null; 
        }
        
        RoomSettingsBean createdBean = bd.createRoomPurpose(bb);
        log.info("Info: Successfully created base class: " + createdBean.getRoompurpose()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        return null; 
    }
}

public boolean isRoomPurposeAvailable(String roompurpose) {
    
    if (roompurpose == null || roompurpose.isEmpty()) {

        log.error("Warning: Attempted to check existence with null or empty base class name."); 
        return false;
    }
    try {
    	RoomSettingsBean b = bd.getRoomPurpose(roompurpose);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + roompurpose + "': " + e.getMessage());       
        return false; 
    }
}

//get all Brand list
public List<RoomSettingsBean> getRoomPurposeList()
{
	RoomSettingsBean sb=new RoomSettingsBean();
	return bd.getAllRoomPurposeNamelist(sb);
}

public List<RoomSettingsBean> getFilterRoomPurposeList(RoomSettingsBean bbean)
{
	
	return bd.getAllRoomPurposeNamelist(bbean);
}

public List<RoomSettingsBean> getRoomPurposeDetail(String floid)
{
	RoomSettingsBean sb=new RoomSettingsBean();
	sb.setRpid(floid);
	return bd.getAllRoomPurposeNamelist(sb);
}

public boolean updateRoomPurpose(RoomSettingsBean bb) {
	boolean updateResult = false;
    try {
        updateResult = bd.updateRoomPurpose(bb);

        if (updateResult) {
            log.info("Service layer: Room Purpose details for updated successfully.");
        } else {
            log.warn("Service layer: Room Purpose with id '" + bb.getRpid() + "' not found for update.");
            log.error("Floor Namewith ID " + bb.getRpid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Room Purpose name " + bb.getRpid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Room Purpose: " + bb.getRpid(), sqlEx);
                log.error("A Room Purpose member with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Room Purpose update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Room Purpose update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Room Purpose for class id: " + bb.getRpid(), ex);
    }
    return updateResult;
}
//Delete Department Details
public boolean deleteRoomPurpose(RoomSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String rpid = bbean.getRpid();
    
    // Handle null or empty input string
    if (rpid == null || rpid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Room purpose with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = rpid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        RoomSettingsBean currentDeleteBean = new RoomSettingsBean();
        currentDeleteBean.setRpid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteRoomPurpose(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for room purpose ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete room purpose with ID: " + trimmedId + ". (DAO returned false)");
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