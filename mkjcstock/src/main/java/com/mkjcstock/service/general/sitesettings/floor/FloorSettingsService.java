package com.mkjcstock.service.general.sitesettings.floor;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean;
import com.mkjcstock.dao.general.sitesettings.FloorSettingsDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class FloorSettingsService {
	
	final static Logger log = LogManager.getLogger(FloorSettingsService.class);
FloorSettingsDao bd;

public FloorSettingsService(){
	bd=new FloorSettingsDao();
}

public FloorSettingsBean createNewFloorName(FloorSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getFloorname() == null || bb.getFloorname().isEmpty()) {
           
            log.error("Error: Floor name cannot be null or empty."); 
            return null;
        }

        String floorname = bb.getFloorname();
        String bloid=bb.getBloid();
        if (isFloorNameAvailable(floorname,bloid)) {
            log.error("Warning: Base class '" + floorname + "' already exists.");
            return null; 
        }
        
        FloorSettingsBean createdBean = bd.create(bb);
        log.info("Info: Successfully created base class: " + createdBean.getBlockname()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        return null; 
    }
}

public boolean isFloorNameAvailable(String floorname,String bloid) {
    
    if (floorname == null || floorname.isEmpty() || bloid==null || bloid.isEmpty()) {

        log.error("Warning: Attempted to check existence with null or empty base class name."); 
        return false;
    }
    try {
    	FloorSettingsBean b = bd.get(floorname,bloid);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + floorname + "': " + e.getMessage());       
        return false; 
    }
}

//get all Brand list
public List<FloorSettingsBean> getFloornameList()
{
	FloorSettingsBean sb=new FloorSettingsBean();
	return bd.getAllFloorNamelist(sb);
}

public List<FloorSettingsBean> getFilterBasedFloorNameList(FloorSettingsBean bbean)
{
	
	return bd.getAllFloorNamelist(bbean);
}

public List<FloorSettingsBean> getFilterBasedFloorNameListDetails(
        FloorSettingsBean bbean) {

    return bd.getFilterBasedFloorNameListDetails(bbean);
}

public List<FloorSettingsBean> getFloorNameDetail(String floid)
{
	FloorSettingsBean sb=new FloorSettingsBean();
	sb.setFloid(floid);
	return bd.getAllFloorNamelist(sb);
}

public boolean updateFloorName(FloorSettingsBean bb) {
	
	
    boolean updateResult = false;

    try {
        updateResult = bd.updateFloorName(bb);

        if (updateResult) {
            log.info("Service layer: Floor Name details for updated successfully.");
        } else {
            log.warn("Service layer: Floor Name with id '" + bb.getFloid() + "' not found for update.");
            log.error("Floor Namewith ID " + bb.getFloid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for floor name " + bb.getFloid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Floor name: " + bb.getFloid(), sqlEx);
                log.error("A Floor Name member with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Floor Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Floor Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Floor Name for class id: " + bb.getFloid(), ex);
    }
    return updateResult;
}

//Delete Department Details
public boolean deleteFloorName(FloorSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String floid = bbean.getFloid();
    
    // Handle null or empty input string
    if (floid == null || floid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Floor name with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = floid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        FloorSettingsBean currentDeleteBean = new FloorSettingsBean();
        currentDeleteBean.setFloid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteFloorName(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Floor name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Floor Name with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public int getActiveFloorCount(String statusname)
{
	FloorSettingsBean bcb=new FloorSettingsBean();
	bcb.setStatus(statusname);
	
return bd.getActiveFloorCount(bcb);	
}
}
