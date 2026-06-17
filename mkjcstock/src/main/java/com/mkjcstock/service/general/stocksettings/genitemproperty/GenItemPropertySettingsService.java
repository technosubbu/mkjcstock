package com.mkjcstock.service.general.stocksettings.genitemproperty;

import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitemproperties.GenericItemPropertiesSettingsBean;
import com.mkjcstock.dao.general.stocksettings.genitemproperties.GenItemPropertiesSettingsDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class GenItemPropertySettingsService {
	
	final static Logger log = LogManager.getLogger(GenItemPropertySettingsService.class);
	GenItemPropertiesSettingsDao dao;

public GenItemPropertySettingsService(){
	dao=new GenItemPropertiesSettingsDao();
}

public GenericItemPropertiesSettingsBean createNewGenItmProperty(GenericItemPropertiesSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getPropertyname() == null || bb.getPropertyname().isEmpty()) {
            log.error("Error: Generic Item property cannot be null or empty."); 
            return null;
        }
        String propertyname = bb.getPropertyname();
        if (isGenericItemPropertyAvailable(propertyname)) {
            log.error("Warning: Base class '" + propertyname + "' already exists.");
            return null; 
        }
        
        GenericItemPropertiesSettingsBean createdBean = dao.createGenericItem(bb);
        log.info("Info: Successfully created base class: " + createdBean.getPropertyname());
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        return null; 
    }
}

public boolean isGenericItemPropertyAvailable(String propertyname) {
    
    if (propertyname == null || propertyname.isEmpty() ) {

        log.error("Warning: Attempted to check existence with null or empty Generic Item property name."); 
        return false;
    }
    try {
    	GenericItemPropertiesSettingsBean b = dao.getGenericItemProperty(propertyname);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + propertyname + "': " + e.getMessage());       
        return false; 
    }
}

public List<GenericItemPropertiesSettingsBean> getAllGenericNamePropertyList(GenericItemPropertiesSettingsBean bbean)
{
	return dao.getAllGenericNamePropertyList(bbean);
}


public boolean updateGenericItemProperty(GenericItemPropertiesSettingsBean bb) {
	boolean updateResult = false;
    try {
        updateResult = dao.updateGenericItemProperty(bb);

        if (updateResult) {
            log.info("Service layer: Generic Item property details for updated successfully.");
        } else {
            log.warn("Service layer: Generic Item property with id '" + bb.getPropertyname() + "' not found for update.");
            log.error("Generic Item property with ID " + bb.getGitpid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Generic Item property " + bb.getGitpid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Generic Item property: " + bb.getGitpid(), sqlEx);
                log.error("A Generic Item property with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Generic Item property update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Generic Item property update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Generic Item property for class id: " + bb.getGitpid(), ex);
    }
    return updateResult;
}

//Delete property name Details
public boolean deleteGenericItemPropertyName(GenericItemPropertiesSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String gitpid = bbean.getGitpid();
    // Handle null or empty input string
    if (gitpid == null || gitpid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Generic Item property name with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }
    // Split the comma-separated string into individual IDs
    String[] idsToDelete = gitpid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        GenericItemPropertiesSettingsBean currentDeleteBean = new GenericItemPropertiesSettingsBean();
        currentDeleteBean.setGitpid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deleteGenericItemProperty(currentDeleteBean);
        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Generic Item property ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Generic Item property with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }
    return allDeletionsSuccessful; // Return overall status
}

}