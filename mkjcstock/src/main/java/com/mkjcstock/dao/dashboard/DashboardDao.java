package com.mkjcstock.dao.dashboard;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.dashboard.DashboardBean;
import com.mkjcstock.dao.connection.DBConnection;

public class DashboardDao {
	
	final static Logger log = LogManager.getLogger(DashboardDao.class);
			
				public int getActiveDepartmentCount(DashboardBean tb)
				{
					int i = 0;
					String statusname=tb.getStatus();
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
								 ps2=cd.prepareStatement("select count(*) from departmenttype where status=?");
									ps2.setString(1, statusname);
									 rs2=ps2.executeQuery();
									while(rs2.next())
									{
										i=Integer.parseInt(rs2.getString(1));
									}
						} catch (SQLException e) {
									e.printStackTrace();
					}
					finally{
						try {
							DBConnection dc=new DBConnection();
						 dc.closeConnection(cd);
						 cd.close();
						 ps2.close();
						 rs2.close();
						  }
						catch (SQLException e)
						 {
						System.out.println(e);	 
						 }
						 }
					return i;
				}
				
				public int getVendorCount()
				{
					int i = 0;
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
								 ps2=cd.prepareStatement("select count(*) from vendorprofile");
									//ps2.setString(1, statusname);
									 rs2=ps2.executeQuery();
									while(rs2.next())
									{
										i=Integer.parseInt(rs2.getString(1));
									}
						} catch (SQLException e) {
									e.printStackTrace();
					}
					finally{
						try {
							DBConnection dc=new DBConnection();
						 dc.closeConnection(cd);
						 cd.close();
						 ps2.close();
						 rs2.close();
						  }
						catch (SQLException e)
						 {
						System.out.println(e);	 
						 }
						 }
					return i;
				}
				
				public int getTotalInvoiceValue()
				{
					int i = 0;
					String status="active";
					Connection cd=null;
					ResultSet rs2=null;
					PreparedStatement ps2=null;
					try {
								 cd=new DBConnection().getconnection();
								 ps2=cd.prepareStatement("select count(*) from invfileattach as i "
								 		+ "inner join academicyear as a on a.acadid=i.acadid where a.status=? ");
									ps2.setString(1, status);
									 rs2=ps2.executeQuery();
									while(rs2.next())
									{
										i=Integer.parseInt(rs2.getString(1));
									}
						} catch (SQLException e) {
									e.printStackTrace();
					}
					finally{
						try {
							DBConnection dc=new DBConnection();
						 dc.closeConnection(cd);
						 cd.close();
						 ps2.close();
						 rs2.close();
						  }
						catch (SQLException e)
						 {
						System.out.println(e);	 
						 }
						 }
					return i;
				}
				
				public int getTotalInvoicecostamt() {
				    int totalCost = 0;
				    String status = "active";
				    
				    String query = "SELECT COALESCE(SUM(i.grandtotamt), 0) AS grdtotamt " +
				                   "FROM vdrinvinfos AS i " +
				                   "INNER JOIN quotationregister AS vi ON vi.qureid = i.qureid " +
				                   "INNER JOIN academicyear AS a ON a.acadid = vi.acadid " +
				                   "WHERE a.status = ?";

				    // Try-with-resources automatically closes connections, statements, and result sets
				    try (Connection cd = new DBConnection().getconnection();
				         PreparedStatement ps2 = cd.prepareStatement(query)) {
				        
				        ps2.setString(1, status);
				        
				        try (ResultSet rs2 = ps2.executeQuery()) {
				            if (rs2.next()) {
				                // Use getInt() directly instead of parsing a String to an Integer
				                totalCost = rs2.getInt("grdtotamt"); 
				            }
				        }
				    } catch (SQLException e) {
				        e.printStackTrace();
				    }
				    
				    return totalCost;
				}

				public int getCurrentMonthTotalInvoiceCost() {
				    int totalCost = 0;
				    String status = "active";
				    
				    // SQL query updated to filter by the current year and current month
				    String query = "SELECT COALESCE(SUM(i.grandtotamt), 0) AS grdtotamt " +
				                   "FROM vdrinvinfos AS i " +
				                   "INNER JOIN quotationregister AS vi ON vi.qureid = i.qureid " +
				                   "INNER JOIN academicyear AS a ON a.acadid = vi.acadid " +
				                   "WHERE a.status = ? " +
				                   "AND EXTRACT(YEAR FROM i.invdate) = EXTRACT(YEAR FROM CURRENT_DATE) " +
				                   "AND EXTRACT(MONTH FROM i.invdate) = EXTRACT(MONTH FROM CURRENT_DATE)";

				    try (Connection cd = new DBConnection().getconnection();
				         PreparedStatement ps2 = cd.prepareStatement(query)) {
				        
				        ps2.setString(1, status);
				        
				        try (ResultSet rs2 = ps2.executeQuery()) {
				            if (rs2.next()) {
				                totalCost = rs2.getInt("grdtotamt"); 
				            }
				        }
				    } catch (SQLException e) {
				        e.printStackTrace();
				    }
				    
				    return totalCost;
				}

				
}
