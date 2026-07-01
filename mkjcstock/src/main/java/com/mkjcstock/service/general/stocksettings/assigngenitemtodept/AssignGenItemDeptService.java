package com.mkjcstock.service.general.stocksettings.assigngenitemtodept;

import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.stocksettings.assignitemtodepartment.AssignGenItemtoDeptBean;
import com.mkjcstock.bean.general.stocksettings.genericitem.GenericItemSettingsBean;
import com.mkjcstock.dao.general.stocksettings.assgenittodept.AssignGenItetoDeptDao;

public class AssignGenItemDeptService {
	
	final static Logger log = LogManager.getLogger(AssignGenItemDeptService.class);
	AssignGenItetoDeptDao dao;

public AssignGenItemDeptService(){
	dao=new AssignGenItetoDeptDao();
}

public boolean createGenItemtoDept(AssignGenItemtoDeptBean bean)
        throws SQLException {

    String[] genitemids = bean.getGenitemid().split(",");
    String depid = bean.getDepid();
    String status="active";
    for (int i = 0; i < genitemids.length; i++) {

        int genitemid = Integer.parseInt(genitemids[i].trim());
        
        //  SERVICE-LEVEL EXISTENCE CHECK (bean-based)
        AssignGenItemtoDeptBean checkBean =
                new AssignGenItemtoDeptBean();
                
        checkBean.setGenitemid(String.valueOf(genitemid));
        checkBean.setDepid(depid);
        checkBean.setStatus(status);
        AssignGenItemtoDeptBean existing = dao.get(checkBean);

        if (existing != null) {
            throw new IllegalArgumentException(
                "The same item already assigned to the concerned Department."
            );
        }
        //  SAFE TO INSERT
        dao.assignItemtoDept(
            genitemid,
            depid,
            bean.getUsername(),
            bean.getStatus()
            
        );
    }

    return true;
}

public boolean isGenItemtoDept(String genitemid,String depid) {
    if (genitemid == null || genitemid.isEmpty() || depid==null || depid.isEmpty()) {
        log.error("Warning: Attempted to check existence with null or "
        		+ "empty Generic Item to Department name."); 
        return false;
    }
    try {
    	AssignGenItemtoDeptBean b = dao.getAlreadyAssignedItemtoDept(genitemid,depid);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence "
        		+ "for '" + genitemid + "': " + e.getMessage());       
        return false; 
    }
}

public List<AssignGenItemtoDeptBean> getAllAssItemtpDept(AssignGenItemtoDeptBean bbean)
{
	return dao.getAllAssItemtoDept(bbean);
}

//Delete property name Details
public boolean deleteAssignedItemintoDept(AssignGenItemtoDeptBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially
    String iadpid = bbean.getIadpid();
    // Handle null or empty input string
    if (iadpid == null || iadpid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Generic Item to Department with null or "
        		+ "empty ID string. Returning false.");
        return false;
    }
    // Split the comma-separated string into individual IDs
    String[] idsToDelete = iadpid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in "
            		+ "the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        AssignGenItemtoDeptBean currentDeleteBean = new AssignGenItemtoDeptBean();
        currentDeleteBean.setIadpid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = dao.deleteAssignedItemintoDept(currentDeleteBean);
        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Generic "
            		+ "Item to Department ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Generic Item to Department with "
            		+ "ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; 
        }
    }
    return allDeletionsSuccessful; // Return overall status
}
public List<AssignGenItemtoDeptBean> searchGenItems(String itemname,String depid) {
    return dao.searchGenItems(itemname,depid);
}
}