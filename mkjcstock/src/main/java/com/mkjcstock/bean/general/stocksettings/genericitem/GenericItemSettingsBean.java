package com.mkjcstock.bean.general.stocksettings.genericitem;

public class GenericItemSettingsBean {
	
private String genitemid;
private String photo;
private String genitemcode;
private String genitemname;
private String description;
private String filepath;
private String filename;
private String username;
private String createdat;
private String itemcode;
private String gitpid;

public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getFilepath() {
	return filepath;
}
public void setFilepath(String filepath) {
	this.filepath = filepath;
}
public String getFilename() {
	return filename;
}
public void setFilename(String filename) {
	this.filename = filename;
}
private String status;

public String getPhoto() {
	return photo;
}
public void setPhoto(String photo) {
	this.photo = photo;
}
public String getGenitemid() {
	return genitemid;
}
public void setGenitemid(String genitemid) {
	this.genitemid = genitemid;
}
public String getGenitemname() {
	return genitemname;
}
public void setGenitemname(String genitemname) {
	this.genitemname = genitemname;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public String getCreatedat() {
	return createdat;
}
public void setCreatedat(String createdat) {
	this.createdat = createdat;
}
public String getGenitemcode() {
	return genitemcode;
}
public void setGenitemcode(String genitemcode) {
	this.genitemcode = genitemcode;
}
public String getItemcode() {
	return itemcode;
}
public void setItemcode(String itemcode) {
	this.itemcode = itemcode;
}
public String getGitpid() {
	return gitpid;
}
public void setGitpid(String gitpid) {
	this.gitpid = gitpid;
}

}