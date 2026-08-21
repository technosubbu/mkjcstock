package com.mkjcstock.service.dashboard;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.dashboard.DashboardBean;
import com.mkjcstock.dao.dashboard.DashboardDao;

public class DashboardService {
	
	final static Logger log = LogManager.getLogger(DashboardService.class);
	DashboardDao bd;
public DashboardService(){
	bd=new DashboardDao();
}

public int getActiveDepartmentCount(String statusname)
{
	DashboardBean bcb=new DashboardBean();
	bcb.setStatus(statusname);
	
return bd.getActiveDepartmentCount(bcb);	
}

public int getVendorCount()
{
	return bd.getVendorCount();	
}

public int getTotalInvoiceValue()
{
	return bd.getTotalInvoiceValue();	
}
public int getTotalInvoicecostamt()
{
	return bd.getTotalInvoicecostamt();	
}
public int getCurrentMonthTotalInvoiceCost()
{
	return bd.getCurrentMonthTotalInvoiceCost();	
}
}
