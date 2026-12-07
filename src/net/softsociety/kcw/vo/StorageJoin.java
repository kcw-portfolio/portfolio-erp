package net.softsociety.kcw.vo;

public class StorageJoin {

	private int seq;
	private int currentAmount;
	private int minAmount;
	private int maxAmount;
	private String materialName;

	public StorageJoin() {

	}

	public StorageJoin(int seq, int currentAmount, int minAmount, int maxAmount, String materialName) {
		this.seq = seq;
		this.currentAmount = currentAmount;
		this.minAmount = minAmount;
		this.maxAmount = maxAmount;
		this.materialName = materialName;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public int getCurrentAmount() {
		return currentAmount;
	}

	public void setCurrentAmount(int currentAmount) {
		this.currentAmount = currentAmount;
	}

	public int getMinAmount() {
		return minAmount;
	}

	public void setMinAmount(int minAmount) {
		this.minAmount = minAmount;
	}

	public int getMaxAmount() {
		return maxAmount;
	}

	public void setMaxAmount(int maxAmount) {
		this.maxAmount = maxAmount;
	}

	public String getMaterialName() {
		return materialName;
	}

	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}

	@Override
	public String toString() {
		return "StorageJoin [seq=" + seq + ", currentAmount=" + currentAmount + ", minAmount=" + minAmount
				+ ", maxAmount=" + maxAmount + ", materialName=" + materialName + "]";
	}

}
