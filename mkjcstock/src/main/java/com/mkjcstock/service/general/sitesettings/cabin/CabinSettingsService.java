package com.mkjcstock.service.general.sitesettings.cabin;

import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.cabin.CabinSettingsBean;
import com.mkjcstock.dao.general.sitesettings.CabinSettingsDao;

import com.mkjcstock.exception.DatabaseConnectionException;

public class CabinSettingsService {
	
	final static Logger log = LogManager.getLogger(CabinSettingsService.class);
	CabinSettingsDao bd;

public CabinSettingsService(){
	bd=new CabinSettingsDao();
}

public CabinSettingsBean createNewCabin(CabinSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getCabinname() == null || bb.getCabinname().isEmpty()) {
            log.error("Error: Cabin Name cannot be null or empty."); 
            return null;
        }
        String cabinname = bb.getCabinname();
        String bloid=bb.getBloid();
        String floid=bb.getFloid();
        String rpid=bb.getRpid();
        String romid=bb.getRomid();
        
        if (isCabinNameAvailable(cabinname,bloid,floid,rpid,romid)) {
            log.error("Warning: '" + cabinname + "' already exists.");
            return null; 
        }
        
        CabinSettingsBean createdBean = bd.createCabinname(bb);
        log.info("Info: Successfully created: " + createdBean.getCabinname()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creation: " + e.getMessage()); 
        return null; 
    }
}

public boolean isCabinNameAvailable(String cabinname,String bloid,String floid,String rpid,String romid) {
    
    if (cabinname == null || cabinname.isEmpty() || bloid==null || bloid.isEmpty() 
    		|| floid == null || floid.isEmpty() || rpid==null || rpid.isEmpty()|| romid==null || romid.isEmpty()) {

        log.error("Warning: Attempted to check existence with null or empty cabin name."); 
        return false;
    }
    try {
    	CabinSettingsBean b = bd.getCabinname(cabinname,bloid,floid,rpid,romid);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + cabinname + "': " + e.getMessage());       
        return false; 
    }
}

public List<CabinSettingsBean> getCabinNameList(CabinSettingsBean bbean)
{
	return bd.getAllCabinnamelist(bbean);
}


public List<CabinSettingsBean> getCabinnameDetail(String cabid)
{
	CabinSettingsBean sb=new CabinSettingsBean();
	sb.setCabid(cabid);
	return bd.getAllCabinnamelist(sb);
}

public boolean updateCabinName(CabinSettingsBean bb) {
	boolean updateResult = false;
    try {
        updateResult = bd.updateCabinname(bb);

        if (updateResult) {
            log.info("Service layer: Cabin Name details for updated successfully.");
        } else {
            log.warn("Service layer: Cabin Name with id '" + bb.getCabid() + "' not found for update.");
            log.error("Cabin Name with ID " + bb.getCabid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Cabin name " + bb.getCabid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Cabin Name " + bb.getCabid(), sqlEx);
                log.error("A Cabin Name with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Cabin Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Cabin Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Cabin Name for class id: " + bb.getCabid(), ex);
    }
    return updateResult;
}
//Delete Department Details
public boolean deleteCabinName(CabinSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String cabid = bbean.getCabid();
    
    // Handle null or empty input string
    if (cabid == null || cabid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Cabin Name with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = cabid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        CabinSettingsBean currentDeleteBean = new CabinSettingsBean();
        currentDeleteBean.setCabid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteCabinName(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for cabin ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete cabin name with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}
}