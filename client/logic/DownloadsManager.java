package logic;

import client_serializer.Serializer;
import connection.Dealer;
import connection.RecieveWorker;

public class DownloadsManager {
	private static DownloadsManager downloadsManager = null;
	
	private Dealer dealer;
	private Serializer serializer;
	
	private DownloadsManager() {
		dealer = Dealer.getInstance();
		serializer = Serializer.getInstance();
	}
	
	public static DownloadsManager getInstance() {
		if(downloadsManager == null)
			downloadsManager = new DownloadsManager();
		return downloadsManager;
	}
	
	public boolean downloadFile(String filename, String owner, String pathToDownload) {
		
		String requestInfo = serializer.getDownloadInfo(filename, owner);
		System.out.println("sunt clientul si trimit cerere download");
		String response = dealer.sendRequest(requestInfo);
		System.out.println("sunt clientul si am primit raspuns la cererea de download \nraspuns: " + response);
		String[] respSplit = response.split(" ");
		if(respSplit[1].equals("true")) {
			int recievedPort = Integer.parseInt(respSplit[2]);
//			int fileSize = Integer.parseInt(respSplit[3]);
			new Thread(new RecieveWorker(pathToDownload, recievedPort, 25)).start();;
		}
		return false;
	}
}
