package com.mkjcstock.dao.usrmgmt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mkjcstock.bean.usrmgmt.UsrMgmtBean;
import com.mkjcstock.dao.connection.DBConnection;

public class UsrMgmtDao {
	//create=======================================
		public UsrMgmtBean create(UsrMgmtBean bb) 
			{
			Connection c = new DBConnection().getconnection();
			PreparedStatement ps = null;
			UsrMgmtBean bbean=new UsrMgmtBean();
			
			try {
				ps = c.prepareStatement("insert into user(userid,name,role,username,password) values(?,?,?,?,?)");

				ps.setString(1, null);
				ps.setString(2,	bb.getName());
				
				ps.setString(4, bb.getRole());
				ps.setString(5, bb.getUsername());
				ps.setString(6, bb.getPassword());
				
				ps.executeUpdate();
				
				bbean.setUsername(bb.getUsername());
				
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
			finally{
				try {
				DBConnection dc=new DBConnection();
				 dc.closeConnection(c);
				 c.close();
				 ps.close();
				  }
				catch (SQLException e)
				 {
				System.out.println("Error"+e);
				 }
				 }
			return bbean;
	}

		public UsrMgmtBean get(String username) {
			Connection c=null;
			UsrMgmtBean bbean=null;
			PreparedStatement s=null;
			ResultSet rs=null;
			List<UsrMgmtBean>l=new ArrayList<UsrMgmtBean>();
			try{
				
				c=new DBConnection().getconnection();
				c.setAutoCommit(false);
				s=c.prepareStatement("select distinct username from user where username=?");
				s.setString(1,username);
				rs=s.executeQuery();
				 c.commit();
				while(rs.next())
				{
					bbean=new UsrMgmtBean();
					bbean.setUsername(rs.getString("username"));
					
					l.add(bbean);
				}
			}catch (SQLException e) {
				
				e.printStackTrace();
				try{
					c.rollback();
				}catch(SQLException e1)
				{
					System.out.println(e1.getMessage());
				}
				}
			finally{
				try {
					DBConnection dc=new DBConnection();
				 dc.closeConnection(c);
				 c.close();
				 s.close();
				 rs.close();
				  }
				catch (SQLException e)
				 {
				System.out.println("Error"+e);

				 }
				 }
				return bbean;
		}
		}
