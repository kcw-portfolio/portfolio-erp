package net.softsociety.kcw.vo;

import java.util.Date;

public class InventoryJoin {
	private int seq;
	private String inventoryDate;
	private String inventoryTypeName;
	private int inventoryAmount;
	private String materialName;
	private int storageCurrAmount;
	private int storageMinAmount;
	private int storageMaxAmount;
	private String contactCompanyName;
	private String contactPhoneNum;
	private String contactAddress;
	private String employeeId;
	private String employeeName;
	private String positionName;
	private String writerId;
	private String writerName;
	
	private Date startDate;
	private Date endDate;

	public InventoryJoin() {

	}

	public InventoryJoin(int seq, String inventoryDate, String inventoryTypeName, int inventoryAmount,
			String materialName, int storageCurrAmount, int storageMinAmount, int storageMaxAmount,
			String contactCompanyName, String contactPhoneNum, String contactAddress, String employeeId,
			String employeeName, String positionName, String writerId, String writerName) {
		this.seq = seq;
		this.inventoryDate = inventoryDate;
		this.inventoryTypeName = inventoryTypeName;
		this.inventoryAmount = inventoryAmount;
		this.materialName = materialName;
		this.storageCurrAmount = storageCurrAmount;
		this.storageMinAmount = storageMinAmount;
		this.storageMaxAmount = storageMaxAmount;
		this.contactCompanyName = contactCompanyName;
		this.contactPhoneNum = contactPhoneNum;
		this.contactAddress = contactAddress;
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.positionName = positionName;
		this.writerName = writerName;
		this.writerId = writerId;
	}
	
	public Date getStartDate() {
		return startDate;
	}

	public String getWriterName() {
		return writerName;
	}

	public String getWriterId() {
		return writerId;
	}

	public void setWriterId(String writerId) {
		this.writerId = writerId;
	}

	public void setWriterName(String writerName) {
		this.writerName = writerName;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getInventoryDate() {
		return inventoryDate;
	}

	public void setInventoryDate(String inventoryDate) {
		this.inventoryDate = inventoryDate;
	}

	public String getInventoryTypeName() {
		return inventoryTypeName;
	}

	public void setInventoryTypeName(String inventoryTypeName) {
		this.inventoryTypeName = inventoryTypeName;
	}

	public int getInventoryAmount() {
		return inventoryAmount;
	}

	public void setInventoryAmount(int inventoryAmount) {
		this.inventoryAmount = inventoryAmount;
	}

	public String getMaterialName() {
		return materialName;
	}

	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}

	public int getStorageCurrAmount() {
		return storageCurrAmount;
	}

	public void setStorageCurrAmount(int storageCurrAmount) {
		this.storageCurrAmount = storageCurrAmount;
	}

	public int getStorageMinAmount() {
		return storageMinAmount;
	}

	public void setStorageMinAmount(int storageMinAmount) {
		this.storageMinAmount = storageMinAmount;
	}

	public int getStorageMaxAmount() {
		return storageMaxAmount;
	}

	public void setStorageMaxAmount(int storageMaxAmount) {
		this.storageMaxAmount = storageMaxAmount;
	}

	public String getContactCompanyName() {
		return contactCompanyName;
	}

	public void setContactCompanyName(String contactCompanyName) {
		this.contactCompanyName = contactCompanyName;
	}

	public String getContactPhoneNum() {
		return contactPhoneNum;
	}

	public void setContactPhoneNum(String contactPhoneNum) {
		this.contactPhoneNum = contactPhoneNum;
	}

	public String getContactAddress() {
		return contactAddress;
	}

	public void setContactAddress(String contactAddress) {
		this.contactAddress = contactAddress;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getPositionName() {
		return positionName;
	}

	public void setPositionName(String positionName) {
		this.positionName = positionName;
	}

	@Override
	public String toString() {
		return "InventoryJoin [seq=" + seq + ", inventoryDate=" + inventoryDate + ", inventoryTypeName="
				+ inventoryTypeName + ", inventoryAmount=" + inventoryAmount + ", materialName=" + materialName
				+ ", storageCurrAmount=" + storageCurrAmount + ", storageMinAmount=" + storageMinAmount
				+ ", storageMaxAmount=" + storageMaxAmount + ", contactCompanyName=" + contactCompanyName
				+ ", contactPhoneNum=" + contactPhoneNum + ", contactAddress=" + contactAddress + ", employeeId="
				+ employeeId + ", employeeName=" + employeeName + ", positionName=" + positionName + ", writerId="
				+ writerId + ", writerName=" + writerName + ", startDate=" + startDate + ", endDate=" + endDate + "]";
	}
}
