package client_serializer;

import logic.FileEntity;

public class Serializer {
	private static Serializer serializer = null;
	
	private Serializer() {
		
	}
	
	public static Serializer getInstance() {
		if(serializer == null)
			serializer = new Serializer();
		return serializer;
	}
	
	public String getLoginInfo(String username, String password) {
		return "login " + username + " " + password + "\n";
	}
	
	public String getSignUpInfo(String username, String password) {
		return "signup " + username + " " + password + "\n";
	}
	
	public String getDownloadInfo(String filename, String owner) {
		return "download " + filename + " " + owner + "\n";
	}
	
	public String getShareInfo(FileEntity file) {
		return "share " + file.getFileName() + " " + file.getOwner() + " " + file.getSize() + "\n";
	}

}
