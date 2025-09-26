package com.al.model;

public class RegisterModel {
	
	int userid;
	String username;
	String fullname;
	String firstname;
	String lastname;
	String email;
	String password;
	int age;
	long phonenumber;
	public RegisterModel() {}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public long getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(long phonenumber) {
		this.phonenumber = phonenumber;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public RegisterModel(int userid,String password, String username, String fullname, String firstname, String lastname, String email,
			int age, long phonenumber) {
		super();
		this.password=password;
		this.userid = userid;
		this.username = username;
		this.fullname = fullname;
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.age = age;
		this.phonenumber = phonenumber;
	}
	@Override
	public String toString() {
		return "RegisterModel [userid=" + userid + ", username=" + username + ", fullname=" + fullname + ", firstname="
				+ firstname + ", lastname=" + lastname + ", email=" + email + ", password=" + password + ", age=" + age
				+ ", phonenumber=" + phonenumber + "]";
	}
	
	
	
}
