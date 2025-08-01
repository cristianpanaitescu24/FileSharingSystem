package connection;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import server.ServerWorker;

public class RecieveWorker implements Runnable{

	private final String pathToDownload;
	private final int fileSize;
	private final int port;
	private Socket senderSocket;
	
	public RecieveWorker(String pathToDownload, int port, int fileSize) {
		this.pathToDownload = pathToDownload;
		this.port = port;
		this.fileSize = fileSize;
	}

	@Override
	public void run() {
		 try {
			System.out.println("port to sender: " + port);
    		senderSocket = new Socket(Dealer.SERVER_ADDRESS, port);
    		
    		//TODO Read from socket output buffer and write to file
    		PrintWriter writer = new PrintWriter(pathToDownload, "UTF-8");
    		BufferedReader in = new BufferedReader(new InputStreamReader(senderSocket.getInputStream()));
			
			while(!in.ready()) {}
			String recv = in.readLine();
			
			writer.println(recv);
    		// mesaj primit, dar nu se scrie in fisier. numai pizda masii stie de ce
			System.out.println("mesaj primit: " + recv);
    		if (senderSocket!=null) 
    			senderSocket.close();
	    }
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
