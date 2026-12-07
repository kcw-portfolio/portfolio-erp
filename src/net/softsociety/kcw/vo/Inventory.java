package net.softsociety.kcw.vo;

import java.util.Date;

public class Inventory {

	private int seq;
	private Date inventoryDate;
	private int inventoryTypeSeq;
	private float inventoryAmount;
	private int storageSeq;
	private int contactSeq;
	private String writerId;

	public Inventory() {

	}

	public Inventory(int seq, Date inventoryDate, int inventoryTypeSeq, float inventoryAmount, int storageSeq,
			int contactSeq, String writerId) {
		this.seq = seq;
		this.inventoryDate = inventoryDate;
		this.inventoryTypeSeq = inventoryTypeSeq;
		this.inventoryAmount = inventoryAmount;
		this.storageSeq = storageSeq;
		this.contactSeq = contactSeq;
		this.writerId = writerId;
	}

	public String getWriterId() {
		return writerId;
	}

	public void setWriterId(String writerId) {
		this.writerId = writerId;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public Date getInventoryDate() {
		return inventoryDate;
	}

	public void setInventoryDate(Date inventoryDate) {
		this.inventoryDate = inventoryDate;
	}

	public int getInventoryTypeSeq() {
		return inventoryTypeSeq;
	}

	public void setInventoryTypeSeq(int inventoryTypeSeq) {
		this.inventoryTypeSeq = inventoryTypeSeq;
	}

	public float getInventoryAmount() {
		return inventoryAmount;
	}

	public void setInventoryAmount(float inventoryAmount) {
		this.inventoryAmount = inventoryAmount;
	}

	public int getStorageSeq() {
		return storageSeq;
	}

	public void setStorageSeq(int storageSeq) {
		this.storageSeq = storageSeq;
	}

	public int getContactSeq() {
		return contactSeq;
	}

	public void setContactSeq(int contactSeq) {
		this.contactSeq = contactSeq;
	}

	@Override
	public String toString() {
		return "Inventory [seq=" + seq + ", inventoryDate=" + inventoryDate + ", inventoryTypeSeq=" + inventoryTypeSeq
				+ ", inventoryAmount=" + inventoryAmount + ", storageSeq=" + storageSeq + ", contactSeq=" + contactSeq
				+ ", writerId=" + writerId + "]";
	}

}
