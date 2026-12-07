package net.softsociety.kcw.vo;

public class Contact {
	
	private int seq;
	private String companyName;
	private String phoneNum;
	private String address;
	private int employeeSeq;
	
	public Contact() {
		
	}
	public Contact(int seq, String companyName, String phoneNum, String address, int employeeSeq) {
		this.seq = seq;
		this.companyName = companyName;
		this.phoneNum = phoneNum;
		this.address = address;
		this.employeeSeq = employeeSeq;
	}
	
	public int getSeq() {
		return seq;
	}
	public void setSeq(int seq) {
		this.seq = seq;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getPhoneNum() {
		return phoneNum;
	}
	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getEmployeeSeq() {
		return employeeSeq;
	}
	public void setEmployeeSeq(int employeeSeq) {
		this.employeeSeq = employeeSeq;
	}
	
	@Override
	public String toString() {
		return "Contact [seq=" + seq + ", companyName=" + companyName + ", phoneNum=" + phoneNum + ", address="
				+ address + ", employeeSeq=" + employeeSeq + "]";
	}


}
