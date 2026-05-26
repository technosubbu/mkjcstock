package com.mkjcstock.dao.authentication.authtable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mkjcstock.bean.authentication.authtable.AuthTable;
import com.mkjcstock.dao.connection.DBConnection;



public class AuthTableDao {
	
	//create=======================================
		public AuthTable create(AuthTable bb) 
			{

			Connection c = new DBConnection().getconnection();
			PreparedStatement ps = null;
			AuthTable bbean=new AuthTable();
			
			try {
				ps = c.prepareStatement("insert into studentiddate(authid,date) values(?,?)");
				ps.setString(1, null);
				ps.setString(2, bb.getDatevalue());
				ps.executeUpdate();
				bbean.setDatevalue(bb.getDatevalue());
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
		public AuthTable getDateDB(String datevalue) {
			Connection c=null;
			AuthTable bbean=null;
			PreparedStatement s=null;
			ResultSet rs=null;
			List<AuthTable>l=new ArrayList<AuthTable>();
			try{
				
				c=new DBConnection().getconnection();
				c.setAutoCommit(false);
				s=c.prepareStatement("select distinct date from studentiddate where date=?");
				s.setString(1, datevalue);
				
				 rs=s.executeQuery();
				 c.commit();
				while(rs.next())
				{
					bbean=new AuthTable();
					bbean.setDatevalue(rs.getString("date"));
					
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

		
		
		public AuthTable getLastAuthId(AuthTable bb)
		{
			Connection cn=null;
			//List<AuthTable> al=new ArrayList<AuthTable>();
			AuthTable al=new AuthTable();
			ResultSet rs=null;
			PreparedStatement s=null;
			try {
				cn=new DBConnection().getconnection();
				cn.setAutoCommit(false);
				s = cn.prepareStatement("select authid from studentiddate order by authid desc limit 1");
			
				rs = s.executeQuery();
				cn.commit();
				while(rs.next())
				{
					bb=new AuthTable();
					bb.setAuthid(rs.getString("authid"));
					String authid=bb.getAuthid();
					//System.out.println(authid);
					//al.add(bb);
				}
			} catch (SQLException e) {
			
				e.printStackTrace();
				try{
					cn.rollback();
				}
				catch(SQLException e1)
				{
					System.out.println(e1.getMessage());
				}
			}
			finally{
				try {
				DBConnection dc=new DBConnection();
				 dc.closeConnection(cn);
				 cn.close();
				 s.close();
				 rs.close();
				  }
				catch (SQLException e)
				 {
				System.out.println("Error"+e);	 
				 }
				 }
			return bb;
		}	
		
}