package net.softsociety.kcw.vo;

public class Material {

	private int seq;
	private String materialName;
	
	public Material() {
		
	}
	public Material(int seq, String materialName) {
		this.seq = seq;
		this.materialName = materialName;
	}


	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getMaterialName() {
		return materialName;
	}

	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}

	@Override
	public String toString() {
		return "Material [seq=" + seq + ", materialName=" + materialName + "]";
	}

}
