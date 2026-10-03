package com.mkjcstock.service.general.academicyear;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.academicyear.AcademicYearBean;
import com.mkjcstock.dao.general.academicyear.AcademicYearDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class AcademicYearService {
	
	final static Logger log = LogManager.getLogger(AcademicYearService.class);
AcademicYearDao bd;
public AcademicYearService(){
	bd=new AcademicYearDao();
}

public AcademicYearBean createNewAcademicYear(AcademicYearBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getAcademicyear() == null || bb.getAcademicyear().isEmpty()) {
            log.error("Error: Academic year cannot be null or empty."); 
            return null;
        }
        String acdemicyear = bb.getAcademicyear();
        if (isAcademicYearAvailable(acdemicyear)) {
            log.error("Warning: Base class '" + acdemicyear + "' already exists.");
            return null; 
        }
        AcademicYearBean createdBean = bd.create(bb);
        log.info("Info: Successfully created base class: " + createdBean.getAcademicyear()); 
        return createdBean;
         	}catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        
        return null; 
    }
}


public boolean isAcademicYearAvailable(String academicyear) {
    
    if (academicyear == null || academicyear.isEmpty()) {

        log.error("Warning: Attempted to check existence with null or empty base class name."); 
        return false;
    }
    try {
    	AcademicYearBean b = bd.get(academicyear);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + academicyear + "': " + e.getMessage());       
        return false; 
    }
}

//get all Brand list
public List<AcademicYearBean> getAcademicYearList()
{
	AcademicYearBean sb=new AcademicYearBean();
	return bd.getAllAcademicYearlist(sb);
			
}
public List<AcademicYearBean> getStatusBasedAcademicYearList(String acstatus)
{
	AcademicYearBean sb=new AcademicYearBean();
	sb.setStatus(acstatus);
	
	return bd.getAllAcademicYearlist(sb);
			
}

public List<AcademicYearBean> getAcademicYearDetail(String acadid)

{
	AcademicYearBean sb=new AcademicYearBean();
	sb.setAcadid(acadid);
	/*System.out.println(depid+" this is service layer");*/
	AcademicYearDao cd= new AcademicYearDao();
	return cd.getAllAcademicYearlist(sb);
			
}




public boolean updateAcademicYear(AcademicYearBean bb) {
	AcademicYearDao sd=new AcademicYearDao();
	
	//
    boolean updateResult = false;

    try {
        updateResult = sd.updateAcademicYear(bb);

        if (updateResult) {
            log.info("Service layer: Academic Year details for updated successfully.");
        } else {
            log.warn("Service layer: Academic Year with id '" + bb.getAcadid() + "' not found for update.");
            log.error("Academic Year with ID " + bb.getAcadid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Academic Year " + bb.getAcadid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Academic Year: " + bb.getAcadid(), sqlEx);
                log.error("A Academic Year member with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Academic Year update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Academic Year update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Academic Year for class id: " + bb.getAcadid(), ex);
    }

    return updateResult;
}

//Delete Department Details
public boolean deleteAcademicYear(AcademicYearBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String acadid = bbean.getAcadid();
    
    // Handle null or empty input string
    if (acadid == null || acadid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Academic Year with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = acadid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        AcademicYearBean currentDeleteBean = new AcademicYearBean();
        currentDeleteBean.setAcadid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteAcademicYear(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Academic Year ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Academic Year with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public int getActiveDepartmentCount(String statusname)
{
	AcademicYearBean bcb=new AcademicYearBean();
	bcb.setStatus(statusname);
	AcademicYearDao dd=new AcademicYearDao();
return dd.getActiveDepartmentCount(bcb);	
}

public List<AcademicYearBean> getLibraryTrackList()
{
	
	return bd.getLast10TagTracks();
			
}
}
