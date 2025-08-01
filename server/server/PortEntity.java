package server;

public class PortEntity {
	private int value;
	private boolean used;

	public PortEntity(int value) {
		this.value = value;
		this.used = false;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}
	
	public boolean isUsed() {
		return this.used;
	}
	
	public void setUsed(boolean used) {
		this.used = used;
	}
}
