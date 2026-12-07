package net.softsociety.kcw.vo;

public class Employee {

	private int seq;
	private String id;
	private String password;
	private String name;
	private int positionSeq;

	public Employee() {

	}

	public Employee(int seq, String id, String password, String name, int positionSeq) {
		this.seq = seq;
		this.id = id;
		this.password = password;
		this.name = name;
		this.positionSeq = positionSeq;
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

	public int getPositionSeq() {
		return positionSeq;
	}

	public void setPositionSeq(int positionSeq) {
		this.positionSeq = positionSeq;
	}

	@Override
	public String toString() {
		return "Employee [seq=" + seq + ", id=" + id + ", password=" + password + ", name=" + name + ", positionSeq="
				+ positionSeq + "]";
	}

}
