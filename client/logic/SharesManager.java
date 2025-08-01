package logic;

import java.io.File;
import java.util.ArrayList;

import client_serializer.Serializer;
import connection.Dealer;

public class SharesManager {
	private static SharesManager sharesManager = null;
	
	private Dealer dealer;
	private Serializer serializer;
	
	private ArrayList<FileEntity> filesShared;
	
	private SharesManager() {
		dealer = Dealer.getInstance();
		serializer = Serializer.getInstance();
		
		filesShared = new ArrayList<FileEntity>();
	}
	
	public static SharesManager getInstance() {
		if(sharesManager == null)
			sharesManager = new SharesManager();
		return sharesManager;
	}
	
	public FileEntity getSharedFileByName(String filename) {
		for(FileEntity f : filesShared) {
			if(f.getFileName().equals(filename))
				return f;
		}
		//return null // TO DO no file found because it was not recently shared
		//hardcored:
		return new FileEntity("uploadedFile.txt", "user", 25);
	}
	
	public boolean shareFile(String filename, String owner) {
		
		String[] filenameSplit = filename.split("/");
		
		String name = filenameSplit[filenameSplit.length - 1];
		
        long size = (new File(filename)).length();
		
		FileEntity file = new FileEntity(name, owner, size);
		
		String requestInfo = serializer.getShareInfo(file);
		
		System.out.println(requestInfo);
		String response = dealer.sendRequest(requestInfo);
		
		System.out.println(response);
		
		if(response.split(" ")[1].equals("true"))
			return true;
		else
			return false;
	}
}
