package net.softsociety.kcw.vo;

public class Camera {
	
	private int seq;
	private String url;
	private String port;
	private String usage;
	public int getSeq() {
		return seq;
	}
	public void setSeq(int seq) {
		this.seq = seq;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getUsage() {
		return usage;
	}
	public void setUsage(String usage) {
		this.usage = usage;
	}
	@Override
	public String toString() {
		return "Camera [seq=" + seq + ", url=" + url + ", port=" + port + ", usage=" + usage + "]";
	}

}
