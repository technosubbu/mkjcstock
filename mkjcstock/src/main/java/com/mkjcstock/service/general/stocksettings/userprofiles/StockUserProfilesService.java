package com.mkjcstock.service.general.stocksettings.userprofiles;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.userprofilesettings.StockUserProfileBean;
import com.mkjcstock.dao.general.stocksettings.userprofile.StockUserProfileDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class StockUserProfilesService {
	
	final static Logger log = LogManager.getLogger(StockUserProfilesService.class);
	StockUserProfileDao bd;

public StockUserProfilesService(){
	bd=new StockUserProfileDao();
}

public StockUserProfileBean createNewService(StockUserProfileBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getUsername() == null || bb.getUsername().isEmpty()) {
            log.error("Error: Stock user Name cannot be null or empty."); 
            return null;
        }

        String username = bb.getUsername();
       
        if (isStockUserNameAvailable(username)) {
            log.error("Warning: User name = '" + username + "' already exists.");
            return null; 
        }
        StockUserProfileBean createdBean = bd.create(bb);
        log.info("Info: Successfully created user name: " + createdBean.getUsername()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while "
        		+ "creating user name: " + e.getMessage()); 
        return null; 
    }
}
public StockUserProfileBean createNewUserSignup(StockUserProfileBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getUsername() == null || bb.getUsername().isEmpty()) {
            log.error("Error: Stock user Name cannot be null or empty."); 
            return null;
        }

        String username = bb.getUsername();
       
        if (isStockUserNameAvailable(username)) {
            log.error("Warning: User name = '" + username + "' already exists.");
            return null; 
        }
        StockUserProfileBean createdBean = bd.create(bb);
        log.info("Info: Successfully created user name: " + createdBean.getUsername()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while "
        		+ "creating user name: " + e.getMessage()); 
        return null; 
    }
}

public boolean isStockUserNameAvailable(String username) {
    
    if (username == null || username.isEmpty() ) {
        log.error("Warning: Attempted to check existence with null or "
        		+ "empty Stock User name."); 
        return false;
    }
    try {
    	StockUserProfileBean b = bd.get(username);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check user name "
        		+ "existence for '" + username + "': " + e.getMessage());       
        return false; 
    }
}

public List<StockUserProfileBean> getFilterBasedStockUserNameList(StockUserProfileBean bbean)
{
	return bd.getAllStockUserNamelist(bbean);
}

public List<StockUserProfileBean> getStockUsernameDetail(String userid)
{
	StockUserProfileBean sb=new StockUserProfileBean();
	sb.setUserid(userid);
	return bd.getAllStockUserNamelist(sb);
}

public boolean updateStockUsername(StockUserProfileBean bb) {

    boolean updateResult = false;
    try {
    	updateResult = bd.updateStockUsernameDetail(bb);

        if (updateResult) {
            log.info("Service layer: Stock User Name details for updated successfully.");
        } else {
            log.warn("Service layer: Stock User Name with id '" + bb.getUserid()+ "' "
            		+ "not found for update.");
            log.error("Stock User Name with ID " + bb.getUserid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Stock User name " + bb.getUserid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Stock User name: " + bb.getUserid(), sqlEx);
                log.error("A Stock User Name member with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Stock User Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Stock User Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Stock User Name for class id: " + bb.getUserid(), ex);
    }
    return updateResult;
}

public boolean updateStockUserImage(StockUserProfileBean bb) {

    boolean updateResult = false;
    try {
    	updateResult = bd.updateStockUserPhotoDetail(bb);

        if (updateResult) {
            log.info("Service layer: Stock User Name details for updated successfully.");
        } else {
            log.warn("Service layer: Stock User Name with id '" + bb.getUserid()+ "' "
            		+ "not found for update.");
            log.error("Stock User Name with ID " + bb.getUserid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Stock User name " + bb.getUserid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Stock User name: " + bb.getUserid(), sqlEx);
                log.error("A Stock User Name member with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Stock User Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Stock User Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Stock User Name for class id: " + bb.getUserid(), ex);
    }
    return updateResult;
}

//Delete Department Details
public boolean deleteStockUserName(StockUserProfileBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String userid = bbean.getUserid();
    
    // Handle null or empty input string
    if (userid == null || userid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Stock User name with null "
        		+ "or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = userid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        StockUserProfileBean currentDeleteBean = new StockUserProfileBean();
        currentDeleteBean.setUserid(trimmedId); 
        // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteStockUsername(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Stock User name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Stock User Name with "
            		+ "ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; 
            // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

}
