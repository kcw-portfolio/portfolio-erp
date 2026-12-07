package net.softsociety.kcw.vo;

public class Storage {

	private int seq;
	private float currentAmount;
	private float minAmount;
	private float maxAmount;
	private int materialSeq;
	
	public Storage() {
		
	}
	public Storage(int seq, float currentAmount, float minAmount, float maxAmount, int materialSeq) {
		this.seq = seq;
		this.currentAmount = currentAmount;
		this.minAmount = minAmount;
		this.maxAmount = maxAmount;
		this.materialSeq = materialSeq;
	}


	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public float getCurrentAmount() {
		return currentAmount;
	}

	public void setCurrentAmount(float currentAmount) {
		this.currentAmount = currentAmount;
	}

	public float getMinAmount() {
		return minAmount;
	}

	public void setMinAmount(float minAmount) {
		this.minAmount = minAmount;
	}

	public float getMaxAmount() {
		return maxAmount;
	}

	public void setMaxAmount(long maxAmount) {
		this.maxAmount = maxAmount;
	}

	public int getMaterialSeq() {
		return materialSeq;
	}

	public void setMaterialSeq(int materialSeq) {
		this.materialSeq = materialSeq;
	}

	@Override
	public String toString() {
		return "Storage [seq=" + seq + ", currentAmount=" + currentAmount + ", minAmount=" + minAmount + ", maxAmount="
				+ maxAmount + ", materialSeq=" + materialSeq + "]";
	}

}
