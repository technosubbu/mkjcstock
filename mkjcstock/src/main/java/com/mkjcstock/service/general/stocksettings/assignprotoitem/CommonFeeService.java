package com.samridhi.service.general.fees.commonfee.type;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;

import com.samridhi.bean.general.fees.commonfee.CommonFeeBean;
import com.samridhi.bean.students.transportfeesetup.StudentsTransportFeeBean;
import com.samridhi.bean.students.tuitionfee.StudentsTuitionFeeBean;
import com.samridhi.controller.export.fees.commonfeereceipt.StudentCommonFeeReceiptPDF;
import com.samridhi.dao.general.fees.commonfee.CommonFeeDao;
import com.samridhi.exception.DaoException;
import com.samridhi.exception.ServiceException;

public class CommonFeeService {
	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(CommonFeeService.class);
	
	
	CommonFeeDao bd;
public CommonFeeService(){
	bd=new CommonFeeDao();
	
}
public CommonFeeBean createCommonFee(CommonFeeBean bb)throws SQLException
{
	CommonFeeBean bbean=null;
	/*System.out.println("Department available: "+!isVillnameAvailable(bb.getVillagename()));*/
	if(!isCommonFeeAvailable(bb.getCommonfee()))
	{
		bbean=bd.create(bb);
		
	}
return bbean;
}

public boolean isCommonFeeAvailable(String commonfee) {
    CommonFeeBean filterBean = new CommonFeeBean(); // Correct: Instantiate the object
    filterBean.setCommonfee(commonfee); // Now you can set its property
    List<CommonFeeBean> matchingCategories = null; // 'getAllStaffCategorylist' returns a List
    try {
        // 'bd' is presumably an instance of a class that contains getAllStaffCategorylist
        // and should be initialized, e.g., via constructor injection or a factory.
        matchingCategories = bd.getAllCommonFeelist(filterBean);
    } catch (Exception e) {
        e.printStackTrace(); // Log the exception properly instead of just printing stack trace
        // Consider re-throwing a custom exception or returning false on error
        return false; // If an error occurs, it means we couldn't verify availability
    }

    // If the list is not null and not empty, it means a matching category was found.
    return matchingCategories != null && !matchingCategories.isEmpty();
}
//get all Brand list
public List<CommonFeeBean> getAllCommonFeelist(CommonFeeBean bb )
{
	
	return bd.getAllCommonFeelist(bb);
			
}



public List<CommonFeeBean> getCommonFeeDetail(String actyid)
{
	CommonFeeBean sb=new CommonFeeBean();
	sb.setAdfid(actyid);
	CommonFeeDao cd= new CommonFeeDao();
	return cd.getAllCommonFeelist(sb);
			
}

public boolean updateCommonFee(CommonFeeBean bb)throws ServiceException {
	
    boolean updateResult = false;

    try {
        updateResult = bd.updateCommonFee(bb);

        if (updateResult) {
            log.info("Service layer: Common Fee details for updated successfully.");
        } else {
            log.warn("Service layer: Common Fee with id '" + bb.getAdfid() + "' not found for update.");
            log.error("Staff Common Fee with ID " + bb.getAdfid() + " not found for update.");
            // Handle as needed: maybe return false or log as shown
        }

    } catch (DaoException e) {
        log.error("Service layer: DAO error occurred for Common Fee " + bb.getAdfid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for accounttype: " + bb.getAdfid(), sqlEx);
                log.error("A Common Fee member with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Common Fee update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Common Fee update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Common Fee for id: " + bb.getAdfid(), ex);
    }

    return updateResult;
}

//Delete Department Details
public boolean deleteCommonFee(CommonFeeBean bbean) {
    boolean allDeletionsSuccessful = true; // Assume success initially

    String stcatidsString = bbean.getAdfid();
    
    // Handle null or empty input string
    if (stcatidsString == null || stcatidsString.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Common Fee with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = stcatidsString.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }

        CommonFeeBean currentDeleteBean = new CommonFeeBean();
        currentDeleteBean.setAdfid(trimmedId); // Set the ID for the current deletion attempt

        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteCommonFee(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Common fee ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Common fee with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public boolean createCommonFeeSetup(CommonFeeBean bean)
        throws SQLException {

    String[] setclaids = bean.getSetclaid().split(",");
    String[] acadids   = bean.getAcadid().split(",");

    if (setclaids.length != acadids.length) {
        throw new IllegalArgumentException(
            "Invalid data: Class and Academic Year mismatch."
        );
    }

    String actyid = bean.getActyid();
    String fee   = bean.getAmount();
    String adfid=bean.getAdfid();
    
    for (int i = 0; i < setclaids.length; i++) {

        int setclaid = Integer.parseInt(setclaids[i].trim());
        int acadid   = Integer.parseInt(acadids[i].trim());

        //  SERVICE-LEVEL EXISTENCE CHECK (bean-based)
        CommonFeeBean checkBean =
                new CommonFeeBean();
        
        checkBean.setAcadid(String.valueOf(acadid));
        checkBean.setSetclaid(String.valueOf(setclaid));
        checkBean.setActyid(String.valueOf(actyid));
        checkBean.setAdfid(adfid);
        CommonFeeBean existing = bd.get(checkBean);

        if (existing != null) {
            throw new IllegalArgumentException(
                "Fee already exists for selected class and academic year."
            );
        }
        String claid = bd.getClaidBySetclaid(String.valueOf(setclaid));

        if (claid == null) {
            throw new IllegalArgumentException(
                "Invalid class-academic mapping for setclaid: " + setclaid
            );
        }

        //  SAFE TO INSERT
        bd.insertCommonFeeSetup(
            acadid,
            setclaid,
            claid,
            actyid,
            fee,
            bean.getUsername(),
            bean.getStatus(),
            adfid
        );
    }

    return true;
}

public List<CommonFeeBean> getCommonFeeSetupDetails(CommonFeeBean tbean)
{
	return bd.getCommonFeeSetupDetails(tbean);
}

public boolean deleteCommonFeeSetup(CommonFeeBean bbean) {
    boolean allDeletionsSuccessful = true; // Assume success initially

    String commfeeid = bbean.getComfeesid();
    
    // Handle null or empty input string
    if (commfeeid == null || commfeeid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Common Fee with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = commfeeid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }

        CommonFeeBean currentDeleteBean = new CommonFeeBean();
        currentDeleteBean.setComfeesid(trimmedId); // Set the ID for the current deletion attempt

        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteCommonFeeSetup(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Common fee ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Common fee with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}
public CommonFeeBean getCommonFeeSummary(   // Un Used service for getting paid details history
        int acadid, int claid, long studid, int actyid, String amountType) {

    return bd.getCommonFeeSummary(acadid, claid, studid, actyid, amountType);
}

public CommonFeeBean createCfAmountfmStu(CommonFeeBean stuPay) {

    

    return bd.createCfAmountfmStu(stuPay);
}

public List<CommonFeeBean> getParticularStudentCommonFeeDetails(CommonFeeBean ab)
{
	return bd.getParticularStudentCommonFeeDetails(ab);
}

public CommonFeeBean createPendingCfAmountfmStu(CommonFeeBean stuPay) {

    

    return bd.createPendingCfAmountfmStu(stuPay);
}

public List<CommonFeeBean> getStudentComFeeBillDetails(CommonFeeBean inputBean)
{
	return bd.getStudentComFeeBillDetails(inputBean);
}


public List<CommonFeeBean> getStudentPaidComFeeBillDetails(CommonFeeBean inputBean)
{
	return bd.getStudentPaidComFeeBillDetails(inputBean);
}

public CommonFeeBean updateCfAmountfmStu(CommonFeeBean stuPay) {

    

    return bd.updateCfAmountfmStu(stuPay);
}

public boolean deleteStuCommonFee(String stufeepayid)
        throws ServiceException {

    try {
    	System.out.println("service "+stufeepayid);
        return bd.deleteStuCommonFee(stufeepayid);

    } catch (Exception e) {

        throw new ServiceException(e.getMessage());
    }
}


public List<CommonFeeBean> getCommonFeeBillDetails(CommonFeeBean feBean)
{
	return bd.getCommonFeeBillDetails(feBean);
}

public File generateCommonFeeReceipt(long cbgid, String tempDir) throws Exception {

    CommonFeeBean tempbean = new CommonFeeBean();
    tempbean.setCbgid(String.valueOf(cbgid));

    //  Get data
    List<CommonFeeBean> list = bd.getCommonFeeBillDetails(tempbean);

    if (list == null || list.isEmpty()) {
        throw new RuntimeException("No data found for cbgid: " + cbgid);
    }

    //  Take first record (since cbgid is unique)
    CommonFeeBean bean = list.get(0);

    String fileName = "ApplicationFeeReceipt_" + cbgid + ".pdf";
    File pdfFile = new File(tempDir, fileName);

    // Generate PDF
    StudentCommonFeeReceiptPDF.createCommonFeePDF(
            pdfFile.getAbsolutePath(),
            bean
    );

    return pdfFile;
}

}