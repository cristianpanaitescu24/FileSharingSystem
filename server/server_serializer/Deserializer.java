package server_serializer;

import server.FileEntity;
import server.UserEntity;

public class Deserializer {
	private static Deserializer deserializer = null;
	
	private Deserializer() {
		
	}
	
	public static Deserializer getInstance() {
		if(deserializer == null)
			deserializer = new Deserializer();
		return deserializer;
	}
	
	public UserEntity getUserEntity(String userName, String password) {
		return new UserEntity(userName, password);
	}

	public FileEntity getFileEntity(String fileName, String owner, long size) {
		return new FileEntity(fileName, owner, size);
	}
}
