package com.mkjcstock.bean.usrmgmt;

public class UsrMgmtBean {
	
private String userid;
private String name;
private String role;
private String username;
private String password;
private String mailaddress;
private String replymessage;
private String dummessage;

public String getDummessage() {
	return dummessage;
}
public void setDummessage(String dummessage) {
	this.dummessage = dummessage;
}
public String getUserid() {
	return userid;
}
public String getName() {
	return name;
}
public String getRole() {
	return role;
}
public String getUsername() {
	return username;
}
public String getPassword() {
	return password;
}

public void setUserid(String userid) {
	this.userid = userid;
}
public void setName(String name) {
	this.name = name;
}
public void setRole(String role) {
	this.role = role;
}
public void setUsername(String username) {
	this.username = username;
}
public void setPassword(String password) {
	this.password = password;
}

public String getMailaddress() {
	return mailaddress;
}
public void setMailaddress(String mailaddress) {
	this.mailaddress = mailaddress;
}
public String getReplymessage() {
	return replymessage;
}
public void setReplymessage(String replymessage) {
	this.replymessage = replymessage;
}

}
