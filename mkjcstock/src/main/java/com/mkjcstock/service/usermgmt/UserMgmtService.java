package com.mkjcstock.service.usermgmt;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.usrmgmt.UsrMgmtBean;
import com.mkjcstock.dao.usrmgmt.UsrMgmtDao;



public class UserMgmtService {
	UsrMgmtBean bbean=null;
	UsrMgmtDao bd;
	
	private static final Logger log = LogManager.getLogger(UserMgmtService.class);
public UserMgmtService(){
	bd=new UsrMgmtDao();

	}
public UsrMgmtBean createNewUser(UsrMgmtBean bb)
{
	
	UsrMgmtBean mbean= null;
	UsrMgmtBean mb=null;
	if(!isUserAvailable(bb.getUsername()))
	{
		bbean=bd.create(bb);
		mbean= new UsrMgmtBean();
bb.getMailaddress();
bb.getUsername();
bb.getPassword();
bb.getDummessage();

String reply=mbean.getReplymessage();

mb=new UsrMgmtBean();

mb.setReplymessage(reply);
}
	return mb;
}
public boolean isUserAvailable(String username)
{
	UsrMgmtBean b = null;
	try {
		b = bd.get(username);
	} catch (Exception e) {
		log.error(e);
	}
	
	if(b!=null)
	{
		return true;	
	}
	else
	{
		return false;
	}
	}


public boolean isUserValueAvailable(String username)
{
	UsrMgmtBean b = null;
	try {
		b = bd.get(username);
	} catch (Exception e) {
		log.error(e);
	}
	
	if(b!=null)
	{
		return true;	
	}
	else
	{
		return false;
	}
	}

}