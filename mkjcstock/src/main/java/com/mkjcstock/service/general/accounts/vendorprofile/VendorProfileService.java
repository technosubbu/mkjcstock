package com.mkjcstock.service.general.accounts.vendorprofile;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.mkjcstock.bean.general.accounts.vendorprofile.VendorProfileBean;
import com.mkjcstock.bean.pricelist.plcomparison.PLComparisonBean;
import com.mkjcstock.dao.connection.DBConnection;
import com.mkjcstock.dao.connection.Manager.transaction.TransactionManager;
import com.mkjcstock.dao.general.accounts.VendorProfileDao;
import com.mkjcstock.dao.general.accounts.VendrProfylDetailsDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class VendorProfileService {
	
	final static Logger log = LogManager.getLogger(VendorProfileService.class);
	VendorProfileDao dao;
	VendrProfylDetailsDao nDao;
	
	private DBConnection db = new DBConnection();
public VendorProfileService(){
	dao=new VendorProfileDao();
	nDao=new VendrProfylDetailsDao();
}

public VendorProfileBean createVedorProfile(VendorProfileBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getBusinessname()== null || bb.getBusinessname().isEmpty()) {
            log.error("Error: Business Name cannot be null or empty."); 
            return null;
        }
        String businessName = bb.getBusinessname();
        String panno=bb.getPancard();
        if (isBusinessNameAvailable(businessName,panno)) {
            log.error("Warning: Business name = '" + businessName + "' already exists.");
            return null; 
        }
        VendorProfileBean createdBean = dao.createVedorProfile(bb);
        log.info("Info: Successfully created Business Name: " + createdBean.getUsername()); 
        return createdBean;
    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while "
        		+ "creating Business Name: " + e.getMessage()); 
        return null; 
    }
}

public boolean isBusinessNameAvailable(String businessname,String panno) {
    
    if (businessname == null || businessname.isEmpty() || panno==null || panno.isEmpty()) {
        log.error("Warning: Attempted to check existence with null or "
        		+ "empty Business name."); 
        return false;
    }
    try {
    	VendorProfileBean b = dao.getBusinessName(businessname,panno);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check business name "
        		+ "existence for '" + businessname + "': " + e.getMessage());       
        return false; 
    }
}

public List<VendorProfileBean> getFilterBasedBusinessNameList(VendorProfileBean bbean)
{
	return dao.getAllBusinessNamelist(bbean);
}

public boolean updateBusinessName(VendorProfileBean bb) {

    boolean updateResult = false;
    try {
    	updateResult = dao.updateBusinessName(bb);

        if (updateResult) {
            log.info("Service layer: Business Name details for updated successfully.");
        } else {
            log.warn("Service layer: Business Name with id '" + bb.getVdrid()+ "' "
            		+ "not found for update.");
            log.error("Business Name with ID " + bb.getVdrid() + " not found for update.");
       }
    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Business Name " + bb.getVdrid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Business Name: " + bb.getVdrid(), sqlEx);
                log.error("A Business Name member with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } 
            else {
                log.error("A SQL error occurred during Business Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Business Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Business Name for class id: " + bb.getVdrid(), ex);
    }
    return updateResult;
}

public boolean updBusinessNameLogo(VendorProfileBean bb) {

    boolean updateResult = false;
    try {
    	updateResult = dao.updBusinessNameLogo(bb);

        if (updateResult) {
            log.info("Service layer: Business Name details for updated successfully.");
        } else {
            log.warn("Service layer: Business Name with id '" + bb.getVdrid()+ "' "
            		+ "not found for update.");
            log.error("Business Name with ID " + bb.getVdrid() + " not found for update.");
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Business Name " + bb.getVdrid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Business Name: " + bb.getVdrid(), sqlEx);
                log.error("A Business Name member with this unique detail already exists. "
                		+ "Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Business Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Business Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating "
        		+ "Business Name for class id: " + bb.getVdrid(), ex);
    }
    return updateResult;
}

//Delete Department Details
public boolean deleteBusinessName(VendorProfileBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String vdrid = bbean.getVdrid();
    
    // Handle null or empty input string
    if (vdrid == null || vdrid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Business name with null "
        		+ "or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = vdrid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        VendorProfileBean currentDeleteBean = new VendorProfileBean();
        currentDeleteBean.setVdrid(trimmedId); 
        // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deleteBusinessName(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Business name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Business name with "
            		+ "ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; 
            // If even one deletion fails, the overall operation is not fully successful
        }
    }
    return allDeletionsSuccessful; // Return overall status
}

public List<VendorProfileBean> getIdBasedVendorDetails(VendorProfileBean bb) {

    Connection con = null;
   
    try {
        con = db.getconnection();

        TransactionManager.begin(con);

        List<VendorProfileBean> list =
        		nDao.getIdBasedVendorDetails(con,bb);

        TransactionManager.commit(con);

        return list;

    } catch (Exception e) {

        TransactionManager.rollback(con);
        return null;

    } finally {

        TransactionManager.end(con);
        db.closeConnection(con);
    }
}

}
