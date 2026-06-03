package com.mkjcstock.service.general.sitesettings.block;

import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.block.BlockSettingsBean;
import com.mkjcstock.dao.general.sitesettings.BlockSettingsDao;
import com.mkjcstock.exception.DatabaseConnectionException;

public class BlockSettingsService {
	
	final static Logger log = LogManager.getLogger(BlockSettingsService.class);
BlockSettingsDao bd;

public BlockSettingsService(){
	bd=new BlockSettingsDao();
}

public BlockSettingsBean createNewBlockName(BlockSettingsBean bb)throws SQLException
{
	try {
        if (bb == null || bb.getBlockname() == null || bb.getBlockname().isEmpty()) {
           
            log.error("Error: Block name cannot be null or empty."); 
            return null;
        }

        String blockname = bb.getBlockname();

        if (isBlockNameAvailable(blockname)) {
            log.error("Warning: Base class '" + blockname + "' already exists.");
            return null; 
        }
        
        BlockSettingsBean createdBean = bd.create(bb);
        log.info("Info: Successfully created base class: " + createdBean.getBlockname()); 
        return createdBean;

    }catch (Exception e) { 
        log.error("Critical Error: An unexpected error occurred while creating base class: " + e.getMessage()); 
        return null; 
    }
}

public boolean isBlockNameAvailable(String blockname) {
    
    if (blockname == null || blockname.isEmpty()) {

        log.error("Warning: Attempted to check existence with null or empty base class name."); 
        return false;
    }
    try {
    	BlockSettingsBean b = bd.get(blockname);
        return b != null; 
    } catch (Exception e) {
        log.error("Error: Failed to check base class existence for '" + blockname + "': " + e.getMessage());       
        return false; 
    }
}

//get all Brand list
public List<BlockSettingsBean> getBlockNameList()
{
	BlockSettingsBean sb=new BlockSettingsBean();
	return bd.getAllBockNamelist(sb);
}

public List<BlockSettingsBean> getFilterBasedBlockNameList(BlockSettingsBean bbean)
{
	
	return bd.getAllBockNamelist(bbean);
}

public List<BlockSettingsBean> getBlockNameDetail(String bloid)
{
	BlockSettingsBean sb=new BlockSettingsBean();
	sb.setBloid(bloid);
	BlockSettingsDao cd= new BlockSettingsDao();
	return cd.getAllBockNamelist(sb);
}

public boolean updateBlockName(BlockSettingsBean bb) {
	BlockSettingsDao sd=new BlockSettingsDao();
	
    boolean updateResult = false;

    try {
        updateResult = sd.updateblock(bb);

        if (updateResult) {
            log.info("Service layer: BLock Name details for updated successfully.");
        } else {
            log.warn("Service layer: BLock Name with id '" + bb.getBloid() + "' not found for update.");
            log.error("BLock Namewith ID " + bb.getBloid() + " not found for update.");
           
        }

    } catch (DatabaseConnectionException e) {
        log.error("Service layer: DAO error occurred for Block name " + bb.getBloid(), e);

        Throwable cause = e.getCause();
        if (cause instanceof SQLException) {
            SQLException sqlEx = (SQLException) cause;
            if (sqlEx.getSQLState() != null && sqlEx.getSQLState().startsWith("23")) {
                // Integrity constraint violation (e.g. duplicate entry)
                log.warn("Duplicate entry for Block name: " + bb.getBloid(), sqlEx);
                log.error("A Block Name member with this unique detail already exists. Please check your input.", sqlEx);
            } else {
                log.error("A SQL error occurred during Block Name update.", sqlEx);
            }
        } else {
            log.error("An internal application error occurred during Block Name update.", e);
        }
    } catch (Exception ex) {
        log.error("Unexpected error in service while updating Block Name for class id: " + bb.getBloid(), ex);
    }

    return updateResult;
}

//Delete Department Details
public boolean deleteBlockName(BlockSettingsBean bbean)
{
	boolean allDeletionsSuccessful = true; // Assume success initially

    String bloid = bbean.getBloid();
    
    // Handle null or empty input string
    if (bloid == null || bloid.trim().isEmpty()) {
        log.warn("Service: Attempt to delete Block name with null or empty ID string. Returning false.");
        return false;
    }

    // Split the comma-separated string into individual IDs
    String[] idsToDelete = bloid.split(",");

    // Iterate through each ID and attempt to delete it
    for (String id : idsToDelete) {
        String trimmedId = id.trim(); // Trim whitespace from each ID
        if (trimmedId.isEmpty()) {
            log.warn("Service: Encountered an empty ID in the comma-separated string. Skipping.");
            continue; // Skip empty strings that might result from extra commas
        }
        BlockSettingsBean currentDeleteBean = new BlockSettingsBean();
        currentDeleteBean.setBloid(trimmedId); // Set the ID for the current deletion attempt
        // Call the DAO method, which now returns a boolean
        boolean currentDeletionStatus = bd.deleteblock(currentDeleteBean);

        if (currentDeletionStatus) {
            log.info("Service: Successfully processed deletion for Block name ID: " + trimmedId);
        } else {
            log.warn("Service: Failed to delete Block Name with ID: " + trimmedId + ". (DAO returned false)");
            allDeletionsSuccessful = false; // If even one deletion fails, the overall operation is not fully successful
        }
    }

    return allDeletionsSuccessful; // Return overall status
}

public int getActiveDepartmentCount(String statusname)
{
	BlockSettingsBean bcb=new BlockSettingsBean();
	bcb.setStatus(statusname);
	BlockSettingsDao dd=new BlockSettingsDao();
return dd.getActiveBlockCount(bcb);	
}
}
