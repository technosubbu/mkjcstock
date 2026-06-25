package com.samridhi.dao.students.studentbasicdetails;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.samridhi.exception.DaoException;
import org.apache.log4j.Logger;
import com.samridhi.bean.students.StudentsBean;
import com.samridhi.dao.connection.DbCon;
import com.samridhi.general.common.DateUtility;


public class StudentBasicDetails {

	private static final long serialVersionUID = 1L;
	private static final Logger log = Logger.getLogger(StudentBasicDetails.class);
	
	// create=======================================
	public StudentsBean create(StudentsBean bb) {

		Connection c = null;
		PreparedStatement ps = null;
		StudentsBean bbean = new StudentsBean();
		 try {
		        c = new DbCon().getconnection(); // Get connection
		   
		        int acadid = 0;

				String sql1 = "SELECT acadid FROM academicyear WHERE status='active'";
				PreparedStatement ps1 = c.prepareStatement(sql1);
				
				ResultSet rs = ps1.executeQuery();

				if(rs.next()){
					acadid = rs.getInt("acadid");
				}else{
				    System.out.println("No classacademic record found");
				}
		        
		       String sql = "insert into students(stucatid, rollno,name,photo,dob,gender,fathername, "
					+ "mothername,fatherphoto,motherphoto,pcontactno,scontactno,religion,community,caste,bloodgroup,commaddress,"
					+"permaaddress,villid,aatharno,status,fatheroccupation,fatheredu,motheroccupation,"
					+ "motheredu,admissiondate) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

		    ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // This is key for retrieving auto-generated IDs
			ps.setString(1, bb.getStucatid());
			ps.setString(2, bb.getRollno());
			//ps.setString(3, bb.getEmisno());
			//ps.setString(4, bb.getAdmissiondate());
			ps.setString(3, bb.getName());
			ps.setString(4, bb.getPhoto());
			ps.setString(5, bb.getDob());
			ps.setString(6, bb.getGender());
			ps.setString(7, bb.getFathername());
			ps.setString(8, bb.getMothername());
			ps.setString(9, bb.getFatherphoto());
			ps.setString(10, bb.getMotherphoto());
			ps.setString(11, bb.getPcontactno());
			ps.setString(12, bb.getScontactno());
			ps.setString(13, bb.getReligion());
			ps.setString(14, bb.getCommunity());
			ps.setString(15, bb.getCaste());
			ps.setString(16, bb.getBloodgroup());
			ps.setString(17,bb.getCommaddress());
			ps.setString(18, bb.getPermaaddress());
			ps.setString(19, bb.getVillid());
			ps.setString(20, bb.getAadhaarno());
			ps.setString(21, bb.getStatus());
			ps.setString(22, bb.getFatheroccupation());
			ps.setString(23, bb.getFatheredu());
			ps.setString(24, bb.getMotheroccupation());
			ps.setString(25, bb.getMotheredu());
			ps.setString(26, bb.getDateofadmissin());
			 int affectedRows = ps.executeUpdate();

		        if (affectedRows == 0) {
		            //throw new SQLException("Creating baseclass failed, no rows affected.");
		            log.error("Creating student profile failed, no rows affected ");
		        }

		        // Retrieve the auto-generated 'claid'
		        try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
		            if (generatedKeys.next()) {
		            	bbean.setStudid(String.valueOf(generatedKeys.getInt(1))); // Assuming claid is an int and the first generated key
		            	
		            	
		            	//2. insert admission student details
						String admitschool = "INSERT INTO studentadmission(acadid,setclaid,claid,studid,"
								+ "status) VALUES(?,?,?,?,?)";

						PreparedStatement stuadPS = c.prepareStatement(admitschool);

						stuadPS.setString(1, String.valueOf(acadid));
						stuadPS.setString(2, bb.getSetclaid());
						stuadPS.setString(3, bb.getClaid());
						stuadPS.setString(4, bbean.getStudid());
						stuadPS.setString(5, "pending");
						
						stuadPS.executeUpdate();
						
						//10. insert student record into classstudents table
						String classtudentsadmit = "INSERT INTO classstudents(acadid,setclaid,studid,"
								+ "status) VALUES(?,?,?,?)";

						PreparedStatement clastuadPS = c.prepareStatement(classtudentsadmit);

						clastuadPS.setString(1, String.valueOf(acadid));
						clastuadPS.setString(2, bb.getSetclaid());
						clastuadPS.setString(3, bbean.getStudid());
						clastuadPS.setString(4, "current");
						
						clastuadPS.executeUpdate();
		            	
		            } else {
		                //throw new SQLException("Creating baseclass failed, no ID obtained.");
		            	log.error("Creating student profile failed, no ID obtained.");
		            }
		        }

		        bbean.setName(bb.getName()); // Set the name from the input bean

		    } catch (SQLException e) {
		    	
		        //System.err.println("Database error during baseclass creation: " + e.getMessage()); // Use System.err for errors
		    	log.error("SQL Exception is "+e);
		    	
		    } finally {
		        
		        try {
		            if (ps != null) {
		                ps.close();
		            }
		        } catch (SQLException e) {
		        	log.error("Error closing PreparedStatement: " + e.getMessage());
		        }
		        if (c != null) {
				    
				    new DbCon().closeConnection(c);
				  }
		    }
		    return bbean;
		}

	
	
	public List<StudentsBean> getAllStudentPersonalDetailslist(StudentsBean bb) {
        List<StudentsBean> baseClasses = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("select s.studid,s.stucatid,s.villid,v.villagename,s.rollno,s.emisno,s.admissiondate,"
        		+ "s.name,s.photo,s.dob,c.category,c.code,s.gender,s.fathername,s.mothername,s.fatherphoto,s.motherphoto,"
        		+ "s.admissiondate,s.motheredu,s.motheroccupation,s.fatheroccupation,s.fatheredu, "
        		+ "s.pcontactno,s.scontactno,s.religion,s.community,s.caste,"
        		+ "s.bloodgroup,s.commaddress,s.permaaddress,s.aatharno,s.status from students as s inner join studentcategory as c on s.stucatid=c.stucatid"
					+ " inner join village as v on v.villid=s.villid");
        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();

        if (bb != null) {
            if (bb.getStudid() != null && !bb.getStudid().isEmpty()) {
                conditions.add("s.studid = ?");
                parameters.add(bb.getStudid());
            }
            if (bb.getStatus() != null && !bb.getStatus().isEmpty()) {
                conditions.add("s.status = ?"); // Using LIKE for partial matches
                parameters.add(bb.getStatus()); // Wildcards for LIKE
            }
            if (bb.getStucatid() != null && !bb.getStucatid().isEmpty()) {
                conditions.add("s.stucatid = ?"); // Using LIKE for partial matches
                parameters.add(bb.getStucatid()); // Wildcards for LIKE
            }
            if (bb.getVillid() != null && !bb.getVillid().isEmpty()) {
                conditions.add("s.villid = ?"); // Using LIKE for partial matches
                parameters.add(bb.getVillid()); // Wildcards for LIKE
            }
            if (bb.getStudentcategoryname() != null && !bb.getStudentcategoryname().isEmpty()) {
                conditions.add("c.category = ?"); // Using LIKE for partial matches
                parameters.add(bb.getStudentcategoryname()); // Wildcards for LIKE
            }
            if (bb.getStucode() != null && !bb.getStucode().isEmpty()) {
                conditions.add("c.code = ?"); // Using LIKE for partial matches
                parameters.add(bb.getStucode()); // Wildcards for LIKE
            }
            
            if (bb.getRollno() != null && !bb.getRollno().isEmpty()) {
                conditions.add("s.rollno = ?"); // Using LIKE for partial matches
                parameters.add(bb.getStucode()); // Wildcards for LIKE
            }
            if (bb.getEmisno() != null && !bb.getEmisno().isEmpty()) {
                conditions.add("s.emisno = ?"); // Using LIKE for partial matches
                parameters.add(bb.getEmisno()); // Wildcards for LIKE
            }
        	}

        if (!conditions.isEmpty()) {
            sqlBuilder.append(" where ").append(String.join(" and ", conditions));
        }
        
     // Append the ORDER BY clause here
        sqlBuilder.append(" order by s.studid asc"); // Example: Order by staff name ascending

        try (Connection cn = new DbCon().getconnection();
             PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

            // Set parameters based on the collected list
            for (int i = 0; i < parameters.size(); i++) {
                s.setObject(i + 1, parameters.get(i));
            }
            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                	StudentsBean currentBb = new StudentsBean();
                	currentBb.setStudid(rs.getString("s.studid"));
                	currentBb.setStucatid(rs.getString("s.stucatid"));
                	currentBb.setVillid(rs.getString("s.villid"));
                	currentBb.setVillagename(rs.getString("v.villagename"));
                	currentBb.setRollno(rs.getString("s.rollno"));
                	currentBb.setEmisno(rs.getString("s.emisno"));
                	
                	String admissiondate=rs.getString("s.admissiondate");
                	String formattedDateAdmissiondate = DateUtility.formatDateString(
                			admissiondate,
    	                    "yyyy-MM-dd", // Input format from MySQL (as String)
    	                    "dd/MM/yyyy"  // Desired output format
    	            );
                	currentBb.setAdmissiondate(formattedDateAdmissiondate != null ? formattedDateAdmissiondate : "Not given");
    				//currentBb.setAdmissiondate(NullableValueCheck.getOptionalString(rs,formattedDateAdmissiondate));
    				//sb.setAccountno(NullableValueCheck.getOptionalStringOrDefaultNotGiven(rs,"s.accountno"));             	
                	currentBb.setName(rs.getString("s.name"));
                	currentBb.setPhoto(rs.getString("s.photo"));
                	
					/*
					 * String dateOfBirthString = rs.getString("s.dob"); String formattedDate =
					 * DateUtility.formatDateString( dateOfBirthString, "yyyy-MM-dd", // Input
					 * format from MySQL (as String) "dd/MM/yyyy" // Desired output format );
					 * currentBb.setDateofbirth(formattedDate);
					 */
    				    				
    				//currentBb.setDateofbirth(rs.getString("s.dateofbirth"));
                	String dateOfBirthString = rs.getString("s.dob");
                	DateUtility.formatDateString( dateOfBirthString, "yyyy-MM-dd", // Input
       					 "dd/MM/yyyy" // Desired output format 
                			);
                	currentBb.setDob(dateOfBirthString);
                	
                	
                	
    				currentBb.setStudentcategoryname(rs.getString("c.category"));
    				currentBb.setStucode(rs.getString("c.code"));
    				currentBb.setGender(rs.getString("s.gender"));
    				currentBb.setFathername(rs.getString("s.fathername"));
    				currentBb.setMothername(rs.getString("s.mothername"));
    				currentBb.setFatherphoto(rs.getString("s.fatherphoto"));
    				currentBb.setMotherphoto(rs.getString("s.motherphoto"));
    				currentBb.setPcontactno(rs.getString("s.pcontactno"));
    				currentBb.setScontactno(rs.getString("s.scontactno"));
    				currentBb.setReligion(rs.getString("s.religion"));
    				currentBb.setCommunity(rs.getString("s.community"));
    				currentBb.setCaste(rs.getString("s.caste"));
    				currentBb.setBloodgroup(rs.getString("s.bloodgroup"));
    				currentBb.setCommaddress(rs.getString("s.commaddress"));
    				currentBb.setPermaaddress(rs.getString("s.permaaddress"));
    				currentBb.setAadhaarno(rs.getString("s.aatharno"));
    				currentBb.setStatus(rs.getString("s.status"));
    				
    				currentBb.setMotheredu(rs.getString("s.motheredu"));
    				currentBb.setMotheroccupation(rs.getString("s.motheroccupation"));
    				currentBb.setFatheredu(rs.getString("s.fatheredu"));
    				currentBb.setFatheroccupation(rs.getString("s.fatheroccupation"));
					
    				/*
					 * String dateOfJoinString = rs.getString("s.dateofjoin"); String
					 * CorrectGeneratedString = DateUtility.formatDateString( dateOfJoinString,
					 * "yyyy-MM-dd", // Input format from MySQL (as String) "dd/MM/yyyy" // Desired
					 * output format );
					 * 
					 * currentBb.setDateofjoin(CorrectGeneratedString);
					 */
    				
    				
    				//currentBb.setBankname(NullableValueCheck.getOptionalStringOrDefaultNotGiven(rs,"s.bankname"));
    				    
                    
                    
                    baseClasses.add(currentBb);
                }
            }
        } catch (SQLException e) {
            log.error("Error retrieving STUDENT DETAILS with filter: " + e.getMessage());
        }
        return baseClasses;
    }

	/*public List<StudentsBean> getTeachingStaffsDetails(StudentsBean sb) {

		Connection cn = null;
		List<StudentsBean> al = new ArrayList<StudentsBean>();
		ResultSet rs = null;
		PreparedStatement s = null;
		try {
			cn = new DbCon().getconnection();
			cn.setAutoCommit(false);
			s = cn.prepareStatement(
					"select s.staffid,s.stcatid,s.villid,v.villagename,s.gender,s.staffcode,s.staffphoto,c.category,s.staffname,s.dateofbirth,s.fathername,s.mothername,s.maritalstatus,"
					+ "s.spousename,s.bloodgroup,s.staffcontactno,s.stafsecondaryno, s.corresaddress,s.permanentaddress,s.dateofjoin,s.dateofquit,"
					+ "s.aadhaarno,s.pan,s.status from students as s inner join staffcategory as c on s.stcatid=c.stcatid"
					+ " inner join village as v on v.villid=s.villid where s.status=? and c.category='TEACHING' order by s.staffid");
			s.setString(1, sb.getStatus());
			rs = s.executeQuery();
			cn.commit();
			while (rs.next()) {
				sb = new StudentsBean();
				
				sb.setStaffid(rs.getString("s.staffid"));
				sb.setStaffcatid(rs.getString("s.stcatid"));
				sb.setVillid(rs.getString("s.villid"));
				sb.setVillagename(rs.getString("v.villagename"));
				sb.setStaffcode(rs.getString("s.staffcode"));
				sb.setStaffphoto(rs.getString("s.staffphoto"));
				sb.setGender(rs.getString("s.gender"));
				sb.setStaffcategoryname(rs.getString("c.category"));
				sb.setStaffname(rs.getString("s.staffname"));
				sb.setDateofbirth(rs.getString("s.dateofbirth"));
				sb.setFathername(rs.getString("s.fathername"));
				sb.setMothername(rs.getString("s.mothername"));
				sb.setMaritalstatus(rs.getString("s.maritalstatus"));
				sb.setSpousename(rs.getString("s.spousename"));
				sb.setBloodgroup(rs.getString("s.bloodgroup"));
				sb.setStaffcontactno(rs.getString("s.staffcontactno"));
				sb.setStafsecondaryno(rs.getString("s.stafsecondaryno"));
				sb.setCorresaddress(rs.getString("s.corresaddress"));
				sb.setPermanentaddress(rs.getString("s.permanentaddress"));
				sb.setDateofjoin(rs.getString("s.dateofjoin"));
				sb.setDateofquit(rs.getString("s.dateofquit"));
				sb.setAadhaarno(rs.getString("s.aadhaarno"));
				sb.setPan(rs.getString("s.pan"));
									
				al.add(sb);
			}
		} catch (SQLException e) {

			e.printStackTrace();
			System.out.println(e);
			try {
				cn.rollback();
			} catch (SQLException e1) {
				System.out.println(e1.getMessage());
			}
		} finally {
			try {
				DbCon dc = new DbCon();
				dc.closeConnection(cn);
				cn.close();
				s.close();
				rs.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
		return al;

	}
	
	public List<StudentsBean> getNonTeachingStaffsDetails(StudentsBean sb) {

		Connection cn = null;
		List<StudentsBean> al = new ArrayList<StudentsBean>();
		ResultSet rs = null;
		PreparedStatement s = null;
		try {
			cn = new DbCon().getconnection();
			cn.setAutoCommit(false);
			s = cn.prepareStatement(
					"select s.staffid,s.stcatid,s.villid,v.villagename,s.gender,s.staffphoto,s.staffcode,c.category,s.staffname,s.dateofbirth,s.fathername,s.mothername,s.maritalstatus,"
					+ "s.spousename,s.bloodgroup,s.staffcontactno,s.stafsecondaryno, s.corresaddress,s.permanentaddress,s.dateofjoin,s.dateofquit,"
					+ "s.aadhaarno,s.pan,s.status from students as s inner join staffcategory as c on s.stcatid=c.stcatid"
					+ " inner join village as v on v.villid=s.villid where s.status=? and c.category='NON TEACHING' order by s.staffid");
			s.setString(1, sb.getStatus());
			rs = s.executeQuery();
			cn.commit();
			while (rs.next()) {
				sb = new StudentsBean();
			
				sb.setStaffid(rs.getString("s.staffid"));
				sb.setStaffcatid(rs.getString("s.stcatid"));
				sb.setVillid(rs.getString("s.villid"));
				sb.setGender(rs.getString("s.gender"));
				sb.setVillagename(rs.getString("v.villagename"));
				sb.setStaffcode(rs.getString("s.staffcode"));
				sb.setStaffphoto(rs.getString("s.staffphoto"));
				sb.setStaffcategoryname(rs.getString("c.category"));
				sb.setStaffname(rs.getString("s.staffname"));
				sb.setDateofbirth(rs.getString("s.dateofbirth"));
				sb.setFathername(rs.getString("s.fathername"));
				sb.setMothername(rs.getString("s.mothername"));
				sb.setMaritalstatus(rs.getString("s.maritalstatus"));
				sb.setSpousename(rs.getString("s.spousename"));
				sb.setBloodgroup(rs.getString("s.bloodgroup"));
				sb.setStaffcontactno(rs.getString("s.staffcontactno"));
				sb.setStafsecondaryno(rs.getString("s.stafsecondaryno"));
				sb.setCorresaddress(rs.getString("s.corresaddress"));
				sb.setPermanentaddress(rs.getString("s.permanentaddress"));
				sb.setDateofjoin(rs.getString("s.dateofjoin"));
				sb.setDateofquit(rs.getString("s.dateofquit"));
				sb.setAadhaarno(rs.getString("s.aadhaarno"));
				sb.setPan(rs.getString("s.pan"));
									
				al.add(sb);
			}
		} catch (SQLException e) {

			e.printStackTrace();
			System.out.println(e);
			try {
				cn.rollback();
			} catch (SQLException e1) {
				System.out.println(e1.getMessage());
			}
		} finally {
			try {
				DbCon dc = new DbCon();
				dc.closeConnection(cn);
				cn.close();
				s.close();
				rs.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
		return al;

	}
	
	public List<StudentsBean> getStaffDetailsCategoryBase(StudentsBean sb) {

		Connection cn = null;
		List<StudentsBean> al = new ArrayList<StudentsBean>();
		ResultSet rs = null;
		PreparedStatement s = null;
		try {
			cn = new DbCon().getconnection();
			cn.setAutoCommit(false);
			s = cn.prepareStatement(
					"select s.staffid,s.stcatid,s.villid,v.villagename,s.staffcode,c.category,s.staffname,s.dateofbirth,s.fathername,s.mothername,s.maritalstatus,"
					+ "s.spousename,s.bloodgroup,s.staffcontactno,s.stafsecondaryno, s.corresaddress,s.permanentaddress,s.dateofjoin,s.dateofquit,"
					+ "s.aadhaarno,s.pan,s.status from students as s inner join staffcategory as c on s.stcatid=c.stcatid"
					+ " inner join village as v on v.villid=s.villid where s.status=? and s.stcatid=?");
			s.setString(1, sb.getStatus());
			s.setString(2, sb.getStaffcatid());
			rs = s.executeQuery();
			cn.commit();
			while (rs.next()) {
				sb = new StudentsBean();
				sb.setStaffid(rs.getString("s.staffid"));
				sb.setStaffcatid(rs.getString("s.stcatid"));
				sb.setVillid(rs.getString("s.villid"));
				sb.setVillagename(rs.getString("v.villagename"));
				sb.setStaffcode(rs.getString("s.staffcode"));
				sb.setStaffcategoryname(rs.getString("c.category"));
				sb.setStaffname(rs.getString("s.staffname"));
				
				String dateOfBirthString = rs.getString("s.dateofbirth");
				String formattedDate = DateUtility.formatDateString(
	                    dateOfBirthString,
	                    "yyyy-MM-dd", // Input format from MySQL (as String)
	                    "dd-MM-yyyy"  // Desired output format
	            );
	            sb.setDateofbirth(formattedDate);
				
				sb.setFathername(rs.getString("s.fathername"));
				sb.setMothername(rs.getString("s.mothername"));
				sb.setMaritalstatus(rs.getString("s.maritalstatus"));
				sb.setSpousename(rs.getString("s.spousename"));
				sb.setBloodgroup(rs.getString("s.bloodgroup"));
				sb.setStaffcontactno(rs.getString("s.staffcontactno"));
				sb.setStafsecondaryno(rs.getString("s.stafsecondaryno"));
				sb.setCorresaddress(rs.getString("s.corresaddress"));
				sb.setPermanentaddress(rs.getString("s.permanentaddress"));
				
				
				
				sb.setDateofjoin(rs.getString("s.dateofjoin"));
				sb.setDateofquit(rs.getString("s.dateofquit"));
				sb.setAadhaarno(rs.getString("s.aadhaarno"));
				sb.setPan(rs.getString("s.pan"));
				al.add(sb);
			}
		} catch (SQLException e) {

			e.printStackTrace();
			System.out.println(e);
			try {
				cn.rollback();
			} catch (SQLException e1) {
				System.out.println(e1.getMessage());
			}
		} finally {
			try {
				DbCon dc = new DbCon();
				dc.closeConnection(cn);
				cn.close();
				s.close();
				rs.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
		return al;

	}
	
	public StudentsBean get(String staffcode) {
		Connection c = null;
		StudentsBean bbean = null;
		PreparedStatement s = null;
		ResultSet rs = null;
		List<StudentsBean> l = new ArrayList<StudentsBean>();
		try {

			c = new DbCon().getconnection();
			c.setAutoCommit(false);
			s = c.prepareStatement("select distinct staffcode from students where staffcode=?");
			s.setString(1, staffcode);

			rs = s.executeQuery();
			c.commit();
			while (rs.next()) {
				bbean = new StudentsBean();
				bbean.setStaffcode(rs.getString("staffcode"));

				l.add(bbean);
			}
		} catch (SQLException e) {

			e.printStackTrace();
			try {
				c.rollback();
			} catch (SQLException e1) {
				System.out.println(e1.getMessage());
			}
		} finally {
			try {
				DbCon dc = new DbCon();
				dc.closeConnection(c);
				c.close();
				s.close();
				rs.close();
			} catch (SQLException e) {
				System.out.println("Error" + e);

			}
		}
		return bbean;

	}

	public List<StudentsBean> getStaffsDetailsBasedonStaffid(StudentsBean sb) {

		Connection cn = null;
		List<StudentsBean> al = new ArrayList<StudentsBean>();
		ResultSet rs = null;
		PreparedStatement s = null;
		try {
			cn = new DbCon().getconnection();
			cn.setAutoCommit(false);
			s = cn.prepareStatement(
					"select s.staffid,s.stcatid,s.villid,v.villagename,s.gender,s.staffcode,s.staffphoto,c.category,s.staffname,s.dateofbirth,s.fathername,s.mothername,s.maritalstatus,"
					+ "s.spousename,s.bloodgroup,s.staffcontactno,s.stafsecondaryno,s.accholdername,s.bankname,s.ifsccode,s.accountno, s.corresaddress,s.permanentaddress,s.dateofjoin,s.dateofquit,"
					+ "s.aadhaarno,s.pan,s.status from students as s inner join staffcategory as c on s.stcatid=c.stcatid"
					+ " inner join village as v on v.villid=s.villid where s.staffid=?");
			s.setString(1, sb.getStaffid());
			rs = s.executeQuery();
			cn.commit();
			while (rs.next()) {
				sb = new StudentsBean();
			
				sb.setStaffid(rs.getString("s.staffid"));
				sb.setStaffcatid(rs.getString("s.stcatid"));
				sb.setVillid(rs.getString("s.villid"));
				sb.setVillagename(rs.getString("v.villagename"));
				sb.setStaffcode(rs.getString("s.staffcode"));
				sb.setStaffphoto(rs.getString("s.staffphoto"));
				sb.setStaffcategoryname(rs.getString("c.category"));
				sb.setStaffname(rs.getString("s.staffname"));
				sb.setGender(rs.getString("s.gender"));
				String dateOfBirthString = rs.getString("s.dateofbirth");
				String formattedDate = DateUtility.formatDateString(
	                    dateOfBirthString,
	                    "yyyy-MM-dd", // Input format from MySQL (as String)
	                    "dd-MM-yyyy"  // Desired output format
	            );
	            sb.setDateofbirth(formattedDate);
	            
		       			
				
				sb.setFathername(rs.getString("s.fathername"));
				sb.setMothername(rs.getString("s.mothername"));
				sb.setMaritalstatus(rs.getString("s.maritalstatus"));
				sb.setSpousename(rs.getString("s.spousename"));
				sb.setBloodgroup(rs.getString("s.bloodgroup"));
				sb.setStaffcontactno(rs.getString("s.staffcontactno"));
				sb.setStafsecondaryno(rs.getString("s.stafsecondaryno"));
				sb.setCorresaddress(rs.getString("s.corresaddress"));
				sb.setPermanentaddress(rs.getString("s.permanentaddress"));
				//sb.setDateofjoin(rs.getString("s.dateofjoin"));
				String dateofjoin = rs.getString("s.dateofjoin");
				String formattedDate1 = DateUtility.formatDateString(
						dateofjoin,
	                    "yyyy-MM-dd", // Input format from MySQL (as String)
	                    "dd-MM-yyyy"  // Desired output format
	            );
	            sb.setDateofjoin(formattedDate1);
	            
				//sb.setDateofquit(rs.getString("s.dateofquit"));
				sb.setAadhaarno(rs.getString("s.aadhaarno"));
				sb.setPan(rs.getString("s.pan"));
				sb.setAccountno(NullableValueCheck.getOptionalStringOrDefaultNotGiven(rs,"s.accountno"));
				sb.setAccholdername(NullableValueCheck.getOptionalStringOrDefaultNotGiven(rs,"s.accholdername"));
				sb.setIfsccode(NullableValueCheck.getOptionalStringOrDefaultNotGiven(rs,"s.ifsccode"));
				sb.setBankname(NullableValueCheck.getOptionalStringOrDefaultNotGiven(rs,"s.bankname"));					
				al.add(sb);
			}
		} catch (SQLException e) {

			e.printStackTrace();
			System.out.println(e);
			try {
				cn.rollback();
			} catch (SQLException e1) {
				System.out.println(e1.getMessage());
			}
		} finally {
			try {
				DbCon dc = new DbCon();
				dc.closeConnection(cn);
				cn.close();
				s.close();
				rs.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
		return al;
	}*/
	
	public boolean updateStudentDetails(StudentsBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String studentId = cb.getStudid();
		StudentsBean sbean = null;
		try {
			sbean = new StudentsBean();
			c = new DbCon().getconnection();
			
			ps = c.prepareStatement("update students set name=?,dob=?,gender=?,fathername=?,mothername=?,pcontactno=?,scontactno=?,"
							+ "religion=?,community=?,caste=?,bloodgroup=?,commaddress=?,permaaddress=?,"
							+ "villid=?,aatharno=?,admissiondate=?,fatheredu=?,fatheroccupation=?,motheredu=?,motheroccupation=? where studid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getName());
			ps.setString(2, cb.getDob());
			ps.setString(3, cb.getGender());
			ps.setString(4, cb.getFathername());
			ps.setString(5, cb.getMothername());
			ps.setString(6, cb.getPcontactno());
			ps.setString(7, cb.getScontactno());
			ps.setString(8, cb.getReligion());
			ps.setString(9, cb.getCommunity());
			ps.setString(10, cb.getCaste());
			ps.setString(11, cb.getBloodgroup());
			ps.setString(12, cb.getCommaddress());
			ps.setString(13, cb.getPermaaddress());
			ps.setString(14, cb.getVillid());
			ps.setString(15, cb.getAadhaarno());
			ps.setString(16, cb.getAdmissiondate());
			ps.setString(17, cb.getFatheredu());
			ps.setString(18, cb.getFatheroccupation());
			ps.setString(19, cb.getMotheredu());
			ps.setString(20, cb.getMotheroccupation());
			ps.setString(21, studentId);

			int rowsAffected=ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm=true;
				
				c.commit();
				sbean.setName(cb.getName());
				//sbean.setTextmessage(updateSuccessfulm);
			}
			else {
                c.rollback(); // Rollback if no rows were affected (e.g., staffid not found)
               updateSuccessfulm=false;
               //sbean.setTextmessage(updateSuccessfulm);
            }
		} catch (SQLException e) {
            log.error("SQL Error during student details update for students id: " + studentId, e);
            try {
                if (c != null && !c.isClosed()) {
                    log.info("Attempting rollback for student: " + studentId);
                    c.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("Error during rollback for student: " + studentId, rollbackEx);
            }
            // Wrap the SQLException in a custom DAO exception and re-throw it
            throw new DaoException("Database error occurred while updating Student details for ID: " + studentId, e);
			}finally {
	           new DbCon().closeConnection(c);
	       
		}
		return updateSuccessfulm;
	}
	
public boolean updateDeleteStudentstatus(StudentsBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String studentId = cb.getStudid();
		StudentsBean sbean = null;
		try {
			sbean = new StudentsBean();
			c = new DbCon().getconnection();
			
			ps = c.prepareStatement("update students set status=? where studid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getStatus());
			ps.setString(2, studentId);

			int rowsAffected=ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm=true;
				
				c.commit();
				sbean.setName(cb.getName());
				//sbean.setTextmessage(updateSuccessfulm);
			}
			else {
                c.rollback(); // Rollback if no rows were affected (e.g., staffid not found)
               updateSuccessfulm=false;
               //sbean.setTextmessage(updateSuccessfulm);
            }
		} catch (SQLException e) {
            log.error("SQL Error during student details delete for students id: " + studentId, e);
            try {
                if (c != null && !c.isClosed()) {
                    log.info("Attempting rollback for student: " + studentId);
                    c.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("Error during rollback for student: " + studentId, rollbackEx);
            }
            // Wrap the SQLException in a custom DAO exception and re-throw it
            throw new DaoException("Database error occurred while deleteing Student details for ID: " + studentId, e);
			}finally {
	           new DbCon().closeConnection(c);
	       
		}
		return updateSuccessfulm;
	}
	
public boolean updateStudentParentPhoto(StudentsBean cb) {
	
	Connection c = null;
	PreparedStatement ps = null;
	boolean updateSuccessfulm = false;
	String studentId = cb.getStudid();
	
	StudentsBean sbean = null;
	try {
		sbean = new StudentsBean();
		c = new DbCon().getconnection();
		
		//ps = c.prepareStatement("update students set fatherphoto=?,admissiondate=? where studid=?");
		ps = c.prepareStatement("update students set fatherphoto=? where studid=?");
		c.setAutoCommit(false);
		ps.setString(1, cb.getFatherphoto());
		//ps.setString(2, cb.getAdmissiondate());
		ps.setString(2, studentId);

		int rowsAffected=ps.executeUpdate();
		if (rowsAffected > 0) {
			updateSuccessfulm=true;
			c.commit();
			sbean.setName(cb.getName());
			//sbean.setTextmessage(updateSuccessfulm);
		}
		else {
            c.rollback(); // Rollback if no rows were affected (e.g., staffid not found)
           updateSuccessfulm=false;
           //sbean.setTextmessage(updateSuccessfulm);
        }
	} catch (SQLException e) {
        log.error("SQL Error during student details update for students id: " + studentId, e);
        try {
            if (c != null && !c.isClosed()) {
                log.info("Attempting rollback for student: " + studentId);
                c.rollback();
            }
        } catch (SQLException rollbackEx) {
            log.error("Error during rollback for student: " + studentId, rollbackEx);
        }
        // Wrap the SQLException in a custom DAO exception and re-throw it
        throw new DaoException("Database error occurred while updating Student details for ID: " + studentId, e);
		}finally {
           new DbCon().closeConnection(c);
       
	}
	return updateSuccessfulm;
}
public boolean updateStudentPhoto(StudentsBean cb) {
	
	Connection c = null;
	PreparedStatement ps = null;
	boolean updateSuccessfulm = false;
	String studentId = cb.getStudid();

	StudentsBean sbean = null;
	try {
		sbean = new StudentsBean();
		c = new DbCon().getconnection();
		
		ps = c.prepareStatement("update students set photo=? where studid=?");
		c.setAutoCommit(false);
		ps.setString(1, cb.getPhoto());
		
		ps.setString(2, studentId);

		int rowsAffected=ps.executeUpdate();
		if (rowsAffected > 0) {
			updateSuccessfulm=true;
			
			c.commit();
			sbean.setName(cb.getName());
			//sbean.setTextmessage(updateSuccessfulm);
		}
		else {
            c.rollback(); // Rollback if no rows were affected (e.g., staffid not found)
           updateSuccessfulm=false;
           //sbean.setTextmessage(updateSuccessfulm);
        }
	} catch (SQLException e) {
        log.error("SQL Error during student details update for students id: " + studentId, e);
        try {
            if (c != null && !c.isClosed()) {
                log.info("Attempting rollback for student: " + studentId);
                c.rollback();
            }
        } catch (SQLException rollbackEx) {
            log.error("Error during rollback for student: " + studentId, rollbackEx);
        }
        // Wrap the SQLException in a custom DAO exception and re-throw it
        throw new DaoException("Database error occurred while updating Student details for ID: " + studentId, e);
		}finally {
           new DbCon().closeConnection(c);
       
	}
	return updateSuccessfulm;
}
	
	public StudentsBean deleteStudent(StudentsBean sb) {

		Connection c = null;
		PreparedStatement ps = null;
		StudentsBean sbean = null;
		String studid = sb.getStudid();
		try {
			sbean = new StudentsBean();
			c = new DbCon().getconnection();
			c.setAutoCommit(false);
			ps = c.prepareStatement("delete from students where studid=?");
			
			ps.setString(1, studid);
			ps.executeUpdate();
			c.commit();
			sbean.setStudid(studid);
		} catch (SQLException e) {

			e.printStackTrace();
			try {
				c.rollback();
			} catch (SQLException e1) {
				System.err.println(e1.getMessage());
			}
		}

		finally {

			DbCon dc = new DbCon();
			dc.closeConnection(c);
			try {
				ps.close();
				c.close();
			} catch (SQLException e) {
				System.err.println("Error" + e);
			}

		}
		return sbean;
	}
	
/*public boolean updateStudentBankDetails(StudentsBean cb) {
		
		Connection c = null;
		PreparedStatement ps = null;
		boolean updateSuccessfulm = false;
		String stuid = cb.getStudid();
		StudentsBean sbean = null;
		try {
			sbean = new StudentsBean();
			c = new DbCon().getconnection();
			
			ps = c.prepareStatement(
					"update students set accholdername=?,bankname=?,ifsccode=?,accountno=? where staffid=?");
			c.setAutoCommit(false);
			ps.setString(1, cb.getAccholdername());
			ps.setString(2, cb.getBankname());
			ps.setString(3, cb.getIfsccode());
			ps.setString(4, cb.getAccountno());
			ps.setString(5, stuid);

			int rowsAffected=ps.executeUpdate();
			if (rowsAffected > 0) {
				updateSuccessfulm=true;
				
				c.commit();
				sbean.setStaffid(cb.getStaffid());
				
			}
			else {
                c.rollback(); // Rollback if no rows were affected (e.g., staffid not found)
               updateSuccessfulm=false;
               
            }
		} catch (SQLException e) {
            log.error("SQL Error during staff details update for staffid: " + employeeid, e);
            try {
                if (c != null && !c.isClosed()) {
                    log.info("Attempting rollback for staffid: " + employeeid);
                    c.rollback();
                }
            } catch (SQLException rollbackEx) {
                log.error("Error during rollback for staffid: " + employeeid, rollbackEx);
            }
            // Wrap the SQLException in a custom DAO exception and re-throw it
            throw new DaoException("Database error occurred while updating staff details for ID: " + employeeid, e);

       
    }finally {
        // Close resources in a null-safe manner
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing PreparedStatement: " + e.getMessage());
        }
        if (c != null) {
		   
		    new DbCon().closeConnection(c);
		    
		}
    }
		return updateSuccessfulm;
	}*/
	
public boolean deleteStudentName(StudentsBean sb) {
    boolean deletionSuccessful = false; // Initialize status to false
    Connection connection = new DbCon().getconnection();
    String studid = sb.getStudid();
    int rowsAffected = 0;

    // Basic validation for the ID
    if (studid == null || studid.trim().isEmpty()) {
        log.warn("DAO: Attempt to delete student name with null or empty ID. Returning false.");
        // No exception thrown, just log and return false
        return false;
    }

    // Use try-with-resources for automatic closing of Connection and PreparedStatement
    try (
         PreparedStatement ps = connection.prepareStatement("delete from students where studid = ?")) {

        connection.setAutoCommit(false); // Start transaction

        ps.setString(1, studid);
        rowsAffected = ps.executeUpdate(); // Execute delete

        if (rowsAffected > 0) {
            connection.commit(); // Commit transaction if successful
            log.info("DAO: Successfully deleted student name with ID: " + studid);
            deletionSuccessful = true; // Set flag to true on success
        } else {
            connection.rollback(); // Rollback if no rows were affected (ID not found)
            log.warn("DAO: No student name found with ID: " + studid + " for deletion. Rolling back and returning false.");
            // deletionSuccessful remains false
        }

    } catch (SQLException e) {
        // Log the SQL exception details
        log.error("DAO: Database error during deletion of student name with ID: " + studid + ". Error: " + e.getMessage(), e);
        try {
            // Attempt rollback on error
            if (e.getSQLState() != null && connection != null && !connection.getAutoCommit()) {
                 connection.rollback();
            }
        } catch (SQLException rollbackEx) {
            log.error("DAO: Error during rollback after failed deletion of student name with ID: " + studid + ". Error: " + rollbackEx.getMessage(), rollbackEx);
        }
        // deletionSuccessful remains false
    } catch (Exception e) {
        // Catch any other unexpected exceptions
        log.error("DAO: An unexpected error occurred while deleting student name with ID: " + studid + ". Error: " + e.getMessage(), e);
        // deletionSuccessful remains false
    }

    return deletionSuccessful; // Return the final status
}

public StudentsBean getStudentCodeIncre(StudentsBean inputBean) {
	StudentsBean resultBean = new StudentsBean();

    String query = "select code, category " +
                   "from studentcategory " +
                   "where stucatid = ?";

    try (Connection cn = new DbCon().getconnection();
         PreparedStatement ps = cn.prepareStatement(query)) {

        ps.setString(1, inputBean.getStucatid());

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String categoryCode = rs.getString("code");   // e.g. te, nt
                String categoryName = rs.getString("category");

                resultBean.setStucode(categoryCode);
                resultBean.setStudentcategoryname(categoryName);

                String studentQuery =
                        "select rollno " +
                        "from students " +
                        "where rollno like ? " +
                        "order by cast(substring(rollno, length(?) + 1) as unsigned) desc " +
                        "limit 1";

                try (PreparedStatement ps1 = cn.prepareStatement(studentQuery)) {
                    ps1.setString(1, categoryCode + "%");
                    ps1.setString(2, categoryCode);

                    try (ResultSet rs1 = ps1.executeQuery()) {
                        if (rs1.next()) {
                            String lastCode = rs1.getString("rollno");
                            String numberPart = lastCode.substring(categoryCode.length());
                            int number;
                            try {
                                number = Integer.parseInt(numberPart) + 1;
                            } catch (NumberFormatException e) {
                                number = 1; // fallback if staffcode is malformed
                            }
                            resultBean.setRollno(categoryCode + number);
                        } else {
                            
                            resultBean.setRollno(categoryCode + "1");
                        }
                    }
                }
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return resultBean;
}


public List<StudentsBean> getEmptyStudentParentPhotoAdmissionDateDetails() {
    List<StudentsBean> baseClasses = new ArrayList<>();
    StringBuilder sqlBuilder = new StringBuilder("select s.studid,s.stucatid,v.villagename,s.rollno,s.name,"
    		+ "s.photo,c.category,s.pcontactno,s.scontactno from students as s inner join studentcategory as c on s.stucatid=c.stucatid"
				+ " inner join village as v on v.villid=s.villid where s.fatherphoto is null or s.fatherphoto='' ");
   
    try (Connection cn = new DbCon().getconnection();
         PreparedStatement s = cn.prepareStatement(sqlBuilder.toString())) {

        // Set parameters based on the collected list
        
        try (ResultSet rs = s.executeQuery()) {
            while (rs.next()) {
            	StudentsBean currentBb = new StudentsBean();
            	currentBb.setStudid(rs.getString("s.studid"));
            	currentBb.setStucatid(rs.getString("s.stucatid"));
            	currentBb.setVillagename(rs.getString("v.villagename"));
            	currentBb.setRollno(rs.getString("s.rollno"));
            	           	
            	         	
            	currentBb.setName(rs.getString("s.name"));
            	currentBb.setPhoto(rs.getString("s.photo"));
            	
				
				currentBb.setStudentcategoryname(rs.getString("c.category"));
				
				currentBb.setPcontactno(rs.getString("s.pcontactno"));
				currentBb.setScontactno(rs.getString("s.scontactno"));
				
				
				
                baseClasses.add(currentBb);
            }
        }
    } catch (SQLException e) {
        log.error("Error retrieving STUDENT DETAILS with filter: " + e.getMessage());
    }
    return baseClasses;
}

public boolean deleteStudentEmisno(StudentsBean cb) {
	
	Connection c = null;
	PreparedStatement ps = null;
	boolean updateSuccessfulm = false;
	String studentId = cb.getStudid();
	StudentsBean sbean = null;
	try {
		sbean = new StudentsBean();
		c = new DbCon().getconnection();
		
		ps = c.prepareStatement("update students set emisno=NULL where studid=?");
		c.setAutoCommit(false);
		//ps.setString(1, cb.getStatus());
		ps.setString(1, studentId);

		int rowsAffected=ps.executeUpdate();
		if (rowsAffected > 0) {
			updateSuccessfulm=true;
			
			c.commit();
			sbean.setName(cb.getName());
			//sbean.setTextmessage(updateSuccessfulm);
		}
		else {
            c.rollback(); // Rollback if no rows were affected (e.g., staffid not found)
           updateSuccessfulm=false;
           //sbean.setTextmessage(updateSuccessfulm);
        }
	} catch (SQLException e) {
        log.error("SQL Error during student details delete for students id: " + studentId, e);
        try {
            if (c != null && !c.isClosed()) {
                log.info("Attempting rollback for student: " + studentId);
                c.rollback();
            }
        } catch (SQLException rollbackEx) {
            log.error("Error during rollback for student: " + studentId, rollbackEx);
        }
        // Wrap the SQLException in a custom DAO exception and re-throw it
        throw new DaoException("Database error occurred while deleteing Student details for ID: " + studentId, e);
		}finally {
           new DbCon().closeConnection(c);
       
	}
	return updateSuccessfulm;
}

public boolean deleteStudentPENno(StudentsBean cb) {
	
	Connection c = null;
	PreparedStatement ps = null;
	boolean updateSuccessfulm = false;
	String studentId = cb.getStudid();
	StudentsBean sbean = null;
	try {
		sbean = new StudentsBean();
		c = new DbCon().getconnection();
		
		ps = c.prepareStatement("update students set penno=NULL where studid=?");
		c.setAutoCommit(false);
		//ps.setString(1, cb.getStatus());
		ps.setString(1, studentId);

		int rowsAffected=ps.executeUpdate();
		if (rowsAffected > 0) {
			updateSuccessfulm=true;
			
			c.commit();
			sbean.setName(cb.getName());
			//sbean.setTextmessage(updateSuccessfulm);
		}
		else {
            c.rollback(); // Rollback if no rows were affected (e.g., staffid not found)
           updateSuccessfulm=false;
           //sbean.setTextmessage(updateSuccessfulm);
        }
	} catch (SQLException e) {
        log.error("SQL Error during student details delete for students id: " + studentId, e);
        try {
            if (c != null && !c.isClosed()) {
                log.info("Attempting rollback for student: " + studentId);
                c.rollback();
            }
        } catch (SQLException rollbackEx) {
            log.error("Error during rollback for student: " + studentId, rollbackEx);
        }
        // Wrap the SQLException in a custom DAO exception and re-throw it
        throw new DaoException("Database error occurred while deleteing Student details for ID: " + studentId, e);
		}finally {
           new DbCon().closeConnection(c);
       
	}
	return updateSuccessfulm;
}

}