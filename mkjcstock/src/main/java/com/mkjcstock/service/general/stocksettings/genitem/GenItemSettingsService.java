package com.mkjcstock.service.general.stocksettings.genitem;

import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.dao.general.stocksettings.genitem.GenItemSettingsDao;
import com.mkjcstock.exception.DatabaseConnectionException;


public class GenItemSettingsService {
	
	final static Logger log = LogManager.getLogger(GenItemSettingsService.class);
	GenItemSettingsDao bd;

public GenItemSettingsService(){
	bd=new GenItemSettingsDao();
}

public GenericItemSettingsBean createNewGenItm(GenericItemSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getGenitemname() == null || bb.getGenitemname().isEmpty()) {
            log.error("Error: Generic Item name cannot be null or empty."); 
            return null;
        }
        String genericitemname = bb.getGenitemname();
        if (isGenericItemAvailable(genericitemname)) {
            log.error("Warning: Base class '" + genericitemname + "' already exists.");
            return null; 
        }
        
        GenericItemSettingsBean createdBean = bd.createGenericItem(bb);
        log.info("Info: Successfully created base class: " + createdBean.getGenitemname()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        return null; 
    }
}

public boolean isGenericItemAvailable(String genericitemname) {
    
    if (genericitemname == null || genericitemname.isEmpty() ) {

        log.error("Warning: Attempted to check existence with null or empty Generic Item name."); 
        return false;
    }
    try {
    	GenericItemSettingsBean b = bd.getGenericItem(genericitemname);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + genericitemname + "': " + e.getMessage());       
        return false; 
    }
}

public List<GenericItemSettingsBean> getAllGenericNamelist(GenericItemSettingsBean bbean)
{
	return bd.getAllGenericNamelist(bbean);
}

public boolean updateGenericItem(GenericItemSettingsBean bb) {
	boolean updateResult = false;
    try {
        updateResult = bd.updateGenericItem(bb);

        if (updateResult) {
            log.info("Service layer: Generic Item details for updated successfully.");
        } else {
            log.warn("Service layer: Generic Item with id '" + bb.getGenitemid() + "' not found for update.");
            log.error("Generic Item with ID " + bb.getGenitemid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Generic Item name " + bb.getGenitemid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Generic Item: " + bb.getGenitemid(), sqlEx);
                log.error("A Generic Item with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Generic Item update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Generic Item update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Generic Item for class id: " + bb.getGenitemid(), ex);
    }
    return updateResult;
}
//Delete Department Details
public boolean deleteGenericItemName(GenericItemSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String genitemid = bbean.getGenitemid();
    // Handle null or empty input string
    if (genitemid == null || genitemid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Generic Item name with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }
    // Split the comma-separated string into individual IDs
    String[] idsToDelete = genitemid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        GenericItemSettingsBean currentDeleteBean = new GenericItemSettingsBean();
        currentDeleteBean.setGenitemid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.updateGenItemnewPhotoDetail(currentDeleteBean);
        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Generic Item ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Generic Item with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }
    return allDeletionsSuccessful; // Return overall status
}

public boolean updateGenItemImage(GenericItemSettingsBean bb) {

    boolean updateResult = false;
    try {
    	updateResult = bd.updateGenItemnewPhotoDetail(bb);

        if (updateResult) {
            log.info("Service layer: Generic Item Name details for updated successfully.");
        } else {
            log.warn("Service layer: Generic Item Name with id '" + bb.getGenitemid()+ "' "
            		+ "not found for update.");
            log.error("Generic Item Name with ID " + bb.getGenitemid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Generic Item Name " + bb.getGenitemid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Generic Item Name: " + bb.getGenitemid(), sqlEx);
                log.error("A Generic Item Name with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Generic Item Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Generic Item Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Generic Item Name for class id: " + bb.getGenitemid(), ex);
    }
    return updateResult;
}

public List<GenericItemSettingsBean> getEmptyGenericItemlist(GenericItemSettingsBean bbean)
{
	return bd.getEmptyGenericItemlist(bbean);
}

public boolean isGenericItemCodeAvailable(String genericitemname) {
    
    if (genericitemname == null || genericitemname.isEmpty() ) {

        log.error("Warning: Attempted to check existence with null or empty Generic Item name."); 
        return false;
    }
    try {
    	GenericItemSettingsBean b = bd.getGenericItemCode(genericitemname);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + genericitemname + "': " + e.getMessage());       
        return false; 
    }
}

public boolean createNewGenItmCode(GenericItemSettingsBean bb) {
	
	String genitemcode=bb.getGenitemcode();
	
	boolean updateResult = false;
    try {
    	
    	if (isGenericItemCodeAvailable(genitemcode)) {
            log.error("Warning: Generic Item '" + genitemcode + "' already exists.");
            return updateResult; 
        }
    	
        updateResult = bd.updateGenericItemCode(bb);

        if (updateResult) {
            log.info("Service layer: Generic Item code details for updated successfully.");
        } else {
            log.warn("Service layer: Generic Item with id '" + bb.getGenitemid() + "' not found for update.");
            log.error("Generic Item with ID " + bb.getGenitemid() + " not found for update.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Generic Item name " + bb.getGenitemid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Generic Item code: " + bb.getGenitemid(), sqlEx);
                log.error("A Generic Item code with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Generic Item code update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Generic Item code update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Generic Item code for class id: " + bb.getGenitemid(), ex);
    }
    return updateResult;
}

public boolean deleteNewGenItmCode(GenericItemSettingsBean bb) {
	boolean updateResult = false;
    try {
    	updateResult = bd.deleteNewGenItmCode(bb);
        if (updateResult) {
            log.info("Service layer: Generic Item code details for deleted successfully.");
        } else {
            log.warn("Service layer: Generic Item with id '" + bb.getGenitemid() + "' not found for deletion.");
            log.error("Generic Item with ID " + bb.getGenitemid() + " not found for deletion.");
        }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for deletion Generic Item " + bb.getGenitemid(), e);
        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Generic Item code: " + bb.getGenitemid(), sqlEx);
            } else {
                log.error("A SQL error occurred during Generic Item code deletion.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Generic Item code deletion.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while deleting Generic Item code for class id: " + bb.getGenitemid(), ex);
    }
    return updateResult;
}

public List<GenericItemSettingsBean>getGenericItemSpecificationlist(GenericItemSettingsBean bbean)
{
	return bd.getGenericItemSpecificationlist(bbean);
}


}
