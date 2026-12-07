package net.softsociety.kcw.vo;

import java.util.Date;

public class Log {

	private int seq;
	private String logContent;
	private int userSeq;
	private String userId;
	private Date logDate;
	
	public Log() {
		
	}

	public Log(int seq, String logContent, int userSeq, String userId, Date logDate) {
		super();
		this.seq = seq;
		this.logContent = logContent;
		this.userSeq = userSeq;
		this.userId = userId;
		this.logDate = logDate;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getLogContent() {
		return logContent;
	}

	public void setLogContent(String logContent) {
		this.logContent = logContent;
	}

	public int getUserSeq() {
		return userSeq;
	}

	public void setUserSeq(int userSeq) {
		this.userSeq = userSeq;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getLogDate() {
		return logDate;
	}

	public void setLogDate(Date logDate) {
		this.logDate = logDate;
	}

	@Override
	public String toString() {
		return "Log [seq=" + seq + ", logContent=" + logContent + ", userSeq=" + userSeq + ", userId=" + userId
				+ ", logDate=" + logDate + "]";
	}
	
	
	
}
