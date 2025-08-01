package server;

public class UserEntity {
	
	private String 		userName;
	private String 		password;
	private boolean 	online;
	private int			port;
	
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public boolean isOnline() {
		return this.online;
	}

	public void setOnline(boolean online) {
		this.online = online;
	}
	
	public int getPort() {
		return port;
	}

	public void setPort(int port) {
		this.port = port;
	}
	
	public UserEntity(String userName, String password) {
		this.userName = userName;
		this.password = password;
	}
	
	@Override
	public String toString() {
		return this.userName + " " + this.password;
	}
	
}
