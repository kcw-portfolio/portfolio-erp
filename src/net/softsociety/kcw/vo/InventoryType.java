package net.softsociety.kcw.vo;

public class InventoryType {

	private int seq;
	private String inventoryTypeName;
	
	public InventoryType() {
		
	}
	public InventoryType(int seq, String inventoryTypeName) {
		this.seq = seq;
		this.inventoryTypeName = inventoryTypeName;
	}


	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getInventoryTypeName() {
		return inventoryTypeName;
	}

	public void setInventoryTypeName(String inventoryTypeName) {
		this.inventoryTypeName = inventoryTypeName;
	}

	@Override
	public String toString() {
		return "InventoryType [seq=" + seq + ", inventoryTypeName=" + inventoryTypeName + "]";
	}

}
