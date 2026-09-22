package com.mkjcstock.service.general.activeservice;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.generalbean.GeneralBean;
import com.mkjcstock.dao.general.activeacadidddepid.GeneralAcadidDepidDao;

public class GeneralService {
	final static Logger log = LogManager.getLogger(GeneralService.class);
	GeneralAcadidDepidDao bd;
	public GeneralService(){
	bd=new GeneralAcadidDepidDao();
	}
	public GeneralBean getActiveDepid(String usernamedetails)
	{
		return bd.getActiveDepid(usernamedetails);
	}
	public GeneralBean getActiveAcademicYear(String status)
	{
		return bd.getActiveAcademicYear(status);
	}
}