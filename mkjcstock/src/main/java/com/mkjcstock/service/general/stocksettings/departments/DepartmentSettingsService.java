package com.mkjcstock.service.general.stocksettings.departments;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.departments.DepartmentSettingsBean;
import com.mkjcstock.dao.general.stocksettings.departmentsettings.DepartmentSettingsDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class DepartmentSettingsService {
	
	final static Logger log = LogManager.getLogger(DepartmentSettingsService.class);
DepartmentSettingsDao bd;

public DepartmentSettingsService(){
	bd=new DepartmentSettingsDao();
}

public DepartmentSettingsBean createNewService(DepartmentSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getDepartmentname() == null || bb.getDepartmentname().isEmpty()) {
           
            log.error("Error: Department name cannot be null or empty."); 
            return null;
        }

        String departmentname = bb.getDepartmentname();
        String depcode=bb.getDepcode();

        if (isDepartmentNameAvailable(departmentname,depcode)) {
            log.error("Warning: Base class '" + departmentname + "' already exists.");
            return null; 
        }
        
        DepartmentSettingsBean createdBean = bd.create(bb);
        log.info("Info: Successfully created base class: " + createdBean.getDepartmentname()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        return null; 
    }
}

public boolean isDepartmentNameAvailable(String departmentname,String depcode) {
    
    if (departmentname == null || departmentname.isEmpty() || depcode==null || depcode.isEmpty()) {

        log.error("Warning: Attempted to check existence with null or empty base "
        		+ "Department name and depcode."); 
        return false;
    }
    try {
    	DepartmentSettingsBean b = bd.get(departmentname,depcode);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check Department class existence "
        		+ "for '" + departmentname + "': " + e.getMessage());       
        return false; 
    }
}

public boolean isDepartmentCodeAvailable(String depcode) {
    
    if ( depcode==null || depcode.isEmpty()) {

        log.error("Warning: Attempted to check existence with null "
        		+ "or empty base Department name and depcode."); 
        return false;
    }
    try {
    	DepartmentSettingsBean b = bd.getCode(depcode);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check Department class "
        		+ "existence for '" + depcode + "': " + e.getMessage());       
        return false; 
    }
}

public List<DepartmentSettingsBean> getFilterBasedDepartmentNameList(DepartmentSettingsBean bbean)
{
	
	return bd.getAllDepartmentNamelist(bbean);
}

public List<DepartmentSettingsBean> getDepartmentNameDetail(String depid)
{
	DepartmentSettingsBean sb=new DepartmentSettingsBean();
	sb.setDepid(depid);
	
	return bd.getAllDepartmentNamelist(sb);
}

public boolean updateDepartmentName(DepartmentSettingsBean bb) {
	DepartmentSettingsDao sd=new DepartmentSettingsDao();
	
			
    boolean updateResult = false;

    try {
    	
    	
    	
        updateResult = sd.updateDepartmentName(bb);

        if (updateResult) {
            log.info("Service layer: Department Name details for updated successfully.");
        } else {
            log.warn("Service layer: Department Name with "
            		+ "id '" + bb.getDepid() + "' not found for update.");
            log.error("Department Name with ID " + bb.getDepid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Department name " + bb.getDepid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Department name: " + bb.getDepid(), sqlEx);
                log.error("A Department Name member with this unique detail "
                		+ "already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Department Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Department Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Department "
        		+ "Name for class id: " + bb.getDepid(), ex);
    }

    return updateResult;
}

//Delete Department Details
public boolean deleteDepartmentName(DepartmentSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String depid = bbean.getDepid();
    
    // Handle null or empty input string
    if (depid == null || depid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Department name with null "
        		+ "or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = depid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        DepartmentSettingsBean currentDeleteBean = new DepartmentSettingsBean();
        currentDeleteBean.setDepid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteDepartmentName(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Department name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Department Name with "
            		+ "ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

}
