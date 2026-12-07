package net.softsociety.kcw.vo;

public class Position {

	private int seq;
	private String positionName;
	private String role;

	public Position() {

	}

	public Position(int seq, String positionName, String role) {
		this.seq = seq;
		this.positionName = positionName;
		this.role = role;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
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
		return "Position [seq=" + seq + ", positionName=" + positionName + ", role=" + role + "]";
	}

}
