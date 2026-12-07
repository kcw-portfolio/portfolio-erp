package net.softsociety.kcw.vo;

public class UserInfo {

	private int seq;
	private String name;
	private String id;
	private int positionSeq;
	private String positionName;
	private String role;

	public UserInfo(int seq, String name, String id, int positionSeq, String positionName, String role) {
		super();
		this.seq = seq;
		this.name = name;
		this.id = id;
		this.role = role;
		this.positionSeq = positionSeq;
		this.positionName = positionName;
	}

	public int getPositionSeq() {
		return positionSeq;
	}

	public void setPositionSeq(int positionSeq) {
		this.positionSeq = positionSeq;
	}

	public String getPositionName() {
		return positionName;
	}

	public void setPositionName(String positionName) {
		this.positionName = positionName;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "UserInfo [seq=" + seq + ", name=" + name + ", id=" + id + ", positionName=" + positionName + ", role="
				+ role + "]";
	}

}
