package server_serializer;

import server.FileEntity;

public class Serializer {
	private static Serializer serializer = null;
	
	private Serializer() {
		
	}
	
	public static Serializer getInstance() {
		if(serializer == null)
			serializer = new Serializer();
		return serializer;
	}
	
	public String getLoginResponse(int port) {
		return "login " + ((port > 0) ? ("true " + String.valueOf(port)) : ("false -1")) + "\n";
		
	}
	
	public String getSignupResponse(boolean res) {
		return (res) ? "signup true\n" : "signup false\n";
	}
	
	public String getShareResponse(boolean res) {
		return (res) ? "share true\n" : "share false\n";
	}
	
	public String getDownloadInfoForSender(FileEntity file, int port) {
		return "send " + file.getFileName() + " " + String.valueOf(port) + "\n";
	}
	
	public String getDownloadInfoForReciever(int port) {
		return "download " + ((port > 0) ? ("true " + String.valueOf(port)) : ("false -1")) + "\n";
	}
}
