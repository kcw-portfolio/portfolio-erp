package net.softsociety.kcw.vo;

public class ContactJoin {

	private int seq;
	private String companyName;
	private String phoneNum;
	private String address;
	private String employeeId;
	private String employeeName;
	private String positionName;
	
	public ContactJoin() {
		
	}

	public ContactJoin(int seq, String companyName, String phoneNum, String address, String employeeId,
			String employeeName, String positionName) {
		this.seq = seq;
		this.companyName = companyName;
		this.phoneNum = phoneNum;
		this.address = address;
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.positionName = positionName;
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

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getPositionName() {
		return positionName;
	}

	public void setPositionName(String positionName) {
		this.positionName = positionName;
	}

	@Override
	public String toString() {
		return "ContactJoin [seq=" + seq + ", companyName=" + companyName + ", phoneNum=" + phoneNum + ", address="
				+ address + ", employeeId=" + employeeId + ", employeeName=" + employeeName + ", positionName="
				+ positionName + "]";
	}
	
}
