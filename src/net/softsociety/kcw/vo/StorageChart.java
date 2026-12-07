package net.softsociety.kcw.vo;

public class StorageChart {
	
	private String materialName;
	private float percentage;
	private float value;
	
	public StorageChart() {};
	public StorageChart(String materialName, float percentage, float value) {
		this.materialName = materialName;
		this.percentage = percentage;
		this.value = value;
	}
	public String getMaterialName() {
		return materialName;
	}
	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}
	public float getPercentage() {
		return percentage;
	}
	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}
	public float getValue() {
		return value;
	}
	public void setValue(float value) {
		this.value = value;
	}
	@Override
	public String toString() {
		return "StorageChart [materialName=" + materialName + ", percentage=" + percentage + ", value=" + value + "]";
	}

}
