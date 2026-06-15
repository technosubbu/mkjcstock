package com.mkjcstock.service.general.stocksettings.assignstafdept;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.assigndepartmenttouser.AssignUsertoDeptBean;
import com.mkjcstock.dao.general.stocksettings.assignusertodept.AssignUsertoDeptDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class AssignStaffintoDeptService {
	
	final static Logger log = LogManager.getLogger(AssignStaffintoDeptService.class);
	AssignUsertoDeptDao bd;

public AssignStaffintoDeptService(){
	bd=new AssignUsertoDeptDao();
}

public AssignUsertoDeptBean createNewService(AssignUsertoDeptBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getUserid() == null || bb.getUserid().isEmpty()||
        		bb.getDepid()==null || bb.getDepid().isEmpty()) {
            log.error("Error: Stock User id and Department id cannot be null or empty."); 
            return null;
        }

        String userid = bb.getUserid();
        String depid=bb.getDepid();
        
        if (isAssignedUserandDeptAvailable(userid,depid)) {
            log.error("Warning: This User already assigned.");
            return null; 
        }
        AssignUsertoDeptBean createdBean = bd.create(bb);
        log.info("Info: Successfully assigned this user into department: " + createdBean.getUserid()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while "
        		+ "assigned user into department: " + e.getMessage()); 
        return null; 
    }
}

public boolean isAssignedUserandDeptAvailable(String userid,String depid) {
    
    if (userid == null || userid.isEmpty() || depid==null || depid.isEmpty() ) {
        log.error("Warning: Attempted to check existence with null or "
        		+ "empty assign a stock User into department."); 
        return false;
    }
    try {
    	
    	AssignUsertoDeptBean b = bd.get(userid);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check the assigned user into department "
        		+ "existence for '" + userid + "': " + e.getMessage());       
        return false; 
    }
}

public List<AssignUsertoDeptBean> getAllAssignStockUserintoDepartment(AssignUsertoDeptBean bbean)
{
	return bd.getAllAssignStockUserintoDepartment(bbean);
}

public boolean updateAssignStockUserName(AssignUsertoDeptBean bb) {

    boolean updateResult = false;
    try {
    	updateResult = bd.updateAssignStaffintoDept(bb);

        if (updateResult) {
            log.info("Service layer:Assign Stock User Name details for updated successfully.");
        } else {
            log.warn("Service layer: Assign Stock User Name with id '" + bb.getUserid()+ "' "
            		+ "not found for update.");
            log.error("Assign User Name with ID " + bb.getUserid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Assign Stock User name " + bb.getUserid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Assign User name: " + bb.getUserid(), sqlEx);
                log.error("A Assign User Name member with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Assign User Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Assign User Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Stock User Name for class id: " + bb.getUserid(), ex);
    }
    return updateResult;
}

//Delete stock user Details
public boolean deleteAssignStaffintoDept(AssignUsertoDeptBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String asusdeid = bbean.getAsusdeid();
    
    // Handle null or empty input string
    if (asusdeid == null || asusdeid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Assign User name with null "
        		+ "or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = asusdeid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        AssignUsertoDeptBean currentDeleteBean = new AssignUsertoDeptBean();
        currentDeleteBean.setAsusdeid(trimmedId); 
        // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteAssignStaffintoDept(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for assigned stock User name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete assigned stock User Name with "
            		+ "ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; 
            // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

}
