package com.model;

public class Data {
	private Long userId;
	private String password;
	private String fullName;
	private String email;
	private Long phoneNo;
	private String gender;
	public Data() {
		super();
		
	}
	public Data(Long userId, String password, String fullName, String email, Long phoneNo, String gender) {
		super();
		this.userId = userId;
		this.password = password;
		this.fullName = fullName;
		this.email = email;
		this.phoneNo = phoneNo;
		this.gender = gender;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(Long phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Data [userId=" + userId + ", password=" + password + ", fullName=" + fullName + ", email=" + email
				+ ", phoneNo=" + phoneNo + ", gender=" + gender + "]";
	}
	
}
