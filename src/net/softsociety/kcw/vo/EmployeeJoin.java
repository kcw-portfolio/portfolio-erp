package net.softsociety.kcw.vo;

public class EmployeeJoin {

	private int seq;
	private String id;
	private String password;
	private String name;
	private String positionName;
	private String role;

	public EmployeeJoin() {

	}

	public EmployeeJoin(int seq, String id, String password, String name, String positionName, String role) {
		this.seq = seq;
		this.id = id;
		this.password = password;
		this.name = name;
		this.positionName = positionName;
		this.role = role;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPositionName() {
		return positionName;
	}

	public void setPositionName(String positionName) {
		this.positionName = positionName;
	}
	

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "EmployeeJoin [seq=" + seq + ", id=" + id + ", password=" + password + ", name=" + name
				+ ", positionName=" + positionName + ", role=" + role + "]";
	}

}
