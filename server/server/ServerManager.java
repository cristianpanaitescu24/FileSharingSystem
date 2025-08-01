package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerManager {

	public final static int SOCKET_PORT = 13300;  // you may change this
	public static UsersManager usersManager;
	public static FilesManager filesManager;
	public static void initUsers() {
		
	}
	
	public static void main (String [] args ) throws IOException {
	    
		ServerSocket serverSocket = null;
	    
	    usersManager = UsersManager.getInstance();
	    filesManager = FilesManager.getInstance();
	    
	    
	    Thread hook = new Thread(new Runnable() {
			
			@Override
			public void run() {
				System.out.println("Write something to exit server.");
				try {
                    System.in.read();
	            } catch (IOException e) {
	                    // TODO Auto-generated catch block
	                    e.printStackTrace();
	            }
				
				//TODO save all to database
				
				saveServerStatusBeforeExit();
				System.out.println("SERVER EXIT!");
				
	            System.exit(0);
			}
		});
	    
	    hook.start();
	    
	    try {
    		serverSocket = new ServerSocket(SOCKET_PORT);
    		while(true) {
    			System.out.println("Waiting...");
		    	Socket clientSocket = null;
		        clientSocket = serverSocket.accept();
		        new Thread(new ServerWorker(clientSocket)).start();
    		}
	    		
	    }
	    finally {
	    	 if (serverSocket!=null) serverSocket.close();
	    }
    }
	
	private static void saveServerStatusBeforeExit() {
		usersManager.saveData();
		filesManager.saveData();
	}

}
