package connection;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import server.ServerWorker;

public class Dealer {
	
	public final static int SOCKET_PORT = 13300;
	public final static String SERVER_ADDRESS = "127.0.0.1";
	
	private static Dealer dealer = null;
	
	private int sendPort;
	
	private OutputStream outputStream;
	private Socket socket;

	private Dealer() {
	}
	
	class FileSenderThread implements Runnable {

		private int port;
		ServerSocket serverSocket;
		
		@Override
		public void run() {
			 try {
		    		serverSocket = new ServerSocket(port);
		    		while(true) {
				    	Socket clientSocket = null;
				        clientSocket = serverSocket.accept();
				        new Thread(new SendWorker(clientSocket)).start();
		    		}
			    		
			 }
			 catch (IOException e) {
				 e.printStackTrace();
			 }
		}
		
		public FileSenderThread(int sendPort) {
			this.port = sendPort;
		}
		
	}
	
	public static Dealer getInstance() {
		if(dealer == null)
			dealer = new Dealer();
		
		dealer.outputStream = null;
		dealer.socket = null;
		
		return dealer;
	}
	
	public String sendRequest(String requestInfo) {
		try {
			socket = new Socket(SERVER_ADDRESS, SOCKET_PORT);
			System.out.println("Connecting...");
			outputStream = socket.getOutputStream();
			
			outputStream.write(requestInfo.getBytes(), 0, requestInfo.length());
			outputStream.flush();
	        
			System.out.println("am trimis");
			
	        BufferedReader bufferedInStream = new BufferedReader(new InputStreamReader(socket.getInputStream()));
	        
	        while(!bufferedInStream.ready()) {}
	        String recv = bufferedInStream.readLine();
			
	        if(socket != null)
	        	socket.close();
	        
	        if(outputStream != null)
	        	outputStream.close();
	        
	        if(bufferedInStream != null)
	        	bufferedInStream.close();
	        
	        return(recv);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	public int getSendPort() {
		return sendPort;
	}

	public void setSendPort(int sendPort) {
		this.sendPort = sendPort;
	}
	
	public void startServerListenerThread() {
		new Thread(new FileSenderThread(sendPort)).start();
	}
}
