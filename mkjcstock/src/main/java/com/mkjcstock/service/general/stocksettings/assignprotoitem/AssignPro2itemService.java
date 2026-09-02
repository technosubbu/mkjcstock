package com.mkjcstock.service.general.stocksettings.assignprotoitem;

import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.assignprotoitem.PropertiesAssigningtoItemBean;
import com.mkjcstock.dao.general.stocksettings.prosetuponitem.PropertiesSetupItemDao;

public class AssignPro2itemService {
	
	final static Logger log = LogManager.getLogger(AssignPro2itemService.class);
	PropertiesSetupItemDao dao;

public AssignPro2itemService(){
	dao=new PropertiesSetupItemDao();
}

public boolean createPropertyAssigntoGenItem(PropertiesAssigningtoItemBean bean)
        throws SQLException {

    String[] gitpids = bean.getGitpid().split(",");
    
    String genitemid = bean.getGenitemid();
    String status="active";
    for (int i = 0; i < gitpids.length; i++) {
        int gitpid = Integer.parseInt(gitpids[i].trim());
               //  SERVICE-LEVEL EXISTENCE CHECK (bean-based)
        PropertiesAssigningtoItemBean checkBean =
                new PropertiesAssigningtoItemBean();
        checkBean.setGitpid(String.valueOf(gitpid));
        checkBean.setGenitemid(genitemid);
        checkBean.setStatus(status);
        PropertiesAssigningtoItemBean existing = dao.get(checkBean);
        if (existing != null) {
            throw new IllegalArgumentException(
                "The same property already assigned to the concerned Item."
            );
        }
        dao.assignPropertytoItem(
            gitpid,
            genitemid,
            bean.getUsername(),
            bean.getStatus()
            );
    }
    return true;
}

public boolean isPropertyAlrAsitoItem(String genitemid,String gitpid) {
    if (genitemid == null || genitemid.isEmpty() || gitpid==null || gitpid.isEmpty()) {
        log.error("Warning: Attempted to check existence with null or "
        		+ "empty Generic Item property name."); 
        return false;
    }
    try {
    	PropertiesAssigningtoItemBean b = dao.getAlreadyAssignedProertyandItem(genitemid,gitpid);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence "
        		+ "for '" + genitemid + "': " + e.getMessage());       
        return false; 
    }
}

public List<PropertiesAssigningtoItemBean> getAllAssignedProertiestoGenericItems(PropertiesAssigningtoItemBean bbean)
{
	return dao.getAllAssignedProertiestoGenericItems(bbean);
}

//Delete property name Details
public boolean deleteAssignGenericItemPropertyName(PropertiesAssigningtoItemBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String prosid = bbean.getProsid();
    // Handle null or empty input string
    if (prosid == null || prosid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Generic Item property name with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }
    // Split the comma-separated string into individual IDs
    String[] idsToDelete = prosid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        PropertiesAssigningtoItemBean currentDeleteBean = new PropertiesAssigningtoItemBean();
        currentDeleteBean.setProsid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deleteAssignedPropertyintoItem(currentDeleteBean);
        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Generic Item property ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Generic Item property with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }
    return allDeletionsSuccessful; // Return overall status
}

public List<PropertiesAssigningtoItemBean> getAllGenItemProperties(PropertiesAssigningtoItemBean bbean)
{
	return dao.getAllGenItemProperties(bbean);
}

public List<PropertiesAssigningtoItemBean> getIndiGenItemProperties(PropertiesAssigningtoItemBean bbean)
{
	//System.out.println("this is service "+bbean.getGenitemid());
	return dao.getIndiGenItemProperties(bbean);
}

public List<PropertiesAssigningtoItemBean> getInvioceIndiGenItemProperties(PropertiesAssigningtoItemBean bbean)
{
	//System.out.println("this is service "+bbean.getGenitemid());
	return dao.getInvioceIndiGenItemProperties(bbean);
}

public List<PropertiesAssigningtoItemBean> getEmptyGenItemProperties(PropertiesAssigningtoItemBean bbean)
{
	return dao.getEmptyGenItemProperties(bbean);
}

}