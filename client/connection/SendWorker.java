package connection;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import logic.FileEntity;
import logic.SharesManager;

public class SendWorker implements Runnable{

	private final Socket sockToServer;
	private ServerSocket sockServerToReceiver;
	private Socket sockToReceiver;
	private String fileName;
	private int portToReceiver;
	
	private BufferedReader in;
	private OutputStream out;
	
	private final SharesManager sharesManager;
	
	public SendWorker(Socket sock) {
		this.sockToServer = sock;
		sharesManager = SharesManager.getInstance();
	}

	@Override
	public void run() {
		try {
			// check the request
			in = new BufferedReader(new InputStreamReader(sockToServer.getInputStream()));
			
			while(!in.ready()) {}
			String recv = in.readLine();
			
			String[] recvSplit = recv.split(" ");
			
			fileName = recvSplit[1];
			portToReceiver = Integer.parseInt(recvSplit[2]);
			
			System.out.println("sunt sender si am primit de la server: " + recv);
			FileEntity fileToSend = sharesManager.getSharedFileByName(fileName);
			
			out = sockToServer.getOutputStream();
			
			String response;
			
			if(fileToSend == null) {
				response = "send false\n";	
			}
			else {
				response = "send true\n";
			}
			System.out.println("sunt senderul si trimit la server: " + response);
			//send respons to server to notify the client that requested download
			out.write(response.getBytes(), 0, response.length());
			out.flush();
			
			if(sockToServer != null)
				sockToServer.close();
			
			System.out.println("sunt senderul si am terminat de comunicat cu serverul. urmeaza sa trimit fisier");
			
			System.out.println("portul catre receiver: " + portToReceiver);
			sockServerToReceiver = new ServerSocket(portToReceiver);
			sockToReceiver = sockServerToReceiver.accept();
			
			out = sockToReceiver.getOutputStream();
			
			String toSendString = "Random message pula mea mare coaie pizda sper sa mearga!\n";
			
			out.write(toSendString.getBytes(), 0, toSendString.length());
			out.flush();
			System.out.println("sunt senderul si am trimis fisier la client");
			if(sockToReceiver != null)
				sockToReceiver.close();
			
			if(sockServerToReceiver != null)
				sockServerToReceiver.close();
	    }
		catch (Exception e) {
			
		}
	}
	
}
