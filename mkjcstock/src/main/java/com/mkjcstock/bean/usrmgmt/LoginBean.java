package com.mkjcstock.bean.usrmgmt;

public class LoginBean {
private String userid;
private String name;
private String role;
private String username;
private String password;
private String type;
private String depcode;



public String getDepcode() {
	return depcode;
}
public void setDepcode(String depcode) {
	this.depcode = depcode;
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

public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
public void setUsername(String username) {
	this.username = username;
}
public void setPassword(String password) {
	this.password = password;
}
}
