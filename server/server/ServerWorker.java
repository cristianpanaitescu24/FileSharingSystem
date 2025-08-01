package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

import connection.Dealer;
import server_serializer.Deserializer;
import server_serializer.Serializer;

public class ServerWorker implements Runnable {

	private final Socket clientSocket;
	private final UsersManager usersManager;
	private final PortsManager portsManager;
	private final FilesManager filesManager;
	private final Serializer serializer;
	private final Deserializer deserializer;
	
	public ServerWorker(Socket clientSocket) {
		this.clientSocket = clientSocket;
		usersManager = UsersManager.getInstance();
		portsManager = PortsManager.getInstance();
		filesManager = FilesManager.getInstance();
		serializer = Serializer.getInstance();
		deserializer = Deserializer.getInstance();
	}
	
	@Override
	public void run() {
		try {
			System.out.println("worker started.");
			BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			
			while(!in.ready()) {}
			String recv = in.readLine();

			parseCommand(recv);
			
			if(clientSocket != null)
				clientSocket.close();
			
			System.out.println("worker finised doing job: " + recv);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}   
    }
	
	private void parseCommand(String recv) {
		System.out.println("server worker got: " + recv);
		
		String[] splitRecv = recv.split(" ");
		
		String command = splitRecv[0];
		
		switch(command) {
		case "login":
			UserEntity user = deserializer.getUserEntity(splitRecv[1], splitRecv[2]);
			solveLogin(user);
			break;
		case "signup":
			UserEntity newUser = deserializer.getUserEntity(splitRecv[1], splitRecv[2]);
			solveSignup(newUser);
			break;
		case "download":
			//to do 25 hardcoded
			FileEntity fileD = deserializer.getFileEntity(splitRecv[1], splitRecv[2], 25);
			solveDownload(fileD);
			break;
		case "share":
			FileEntity fileS = deserializer.getFileEntity(splitRecv[1], splitRecv[2], Long.parseLong(splitRecv[3]));
			solveShare(fileS);
			break;
		default:
			break;
		}
	}
	
	private void solveLogin(UserEntity user) {
		int port = usersManager.AutentificateUser(user);
		
		String responseInfo = serializer.getLoginResponse(port);
			
		respondToClient(responseInfo);
	}
	
	private void solveSignup(UserEntity user) {
		boolean validity = usersManager.CreateUser(user);
		
		String responseInfo = serializer.getSignupResponse(validity);
		
		respondToClient(responseInfo);
	}
	
	private void solveDownload(FileEntity file) {
		
		long fileSize = filesManager.getFileSize(file);
		String responseInfo = "download false\n";
		
		if(fileSize > 0) {
			//ask the sender.
			int senderPort = usersManager.getUserPortByName(file.getOwner());
			if(senderPort > 0) {
				OutputStream out;
				BufferedReader in;
				int portForCommunication;
				try {
					// ask the sender for permission
					System.out.println("sunt server si o sa ma conectez la sender");
					Socket socket = new Socket(Dealer.SERVER_ADDRESS, senderPort);
					System.out.println("sunt server si m-am conectat la sender");
					portForCommunication = portsManager.getFirstUnusedPort();
					
					System.out.println("server: am gasit portul: " + portForCommunication);
					String request = serializer.getDownloadInfoForSender(file, portForCommunication);
					
					out = socket.getOutputStream();
					
					out.write(request.getBytes(), 0, request.length());
					out.flush();
					
					System.out.println("sunt server si am trimis la sender");
					// check the answear
					in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
					
					while(!in.ready()) {}
					String recv = in.readLine();
					
					// if true sent successful response to receiver;
					if(recv.split(" ")[1].equals("true")) {
						responseInfo = serializer.getDownloadInfoForReciever(portForCommunication);
					}
					
					System.out.println("sunt server si am primit false/true de la sender: " + responseInfo);
					if(socket != null)
						socket.close();
					
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		}
		
		respondToClient(responseInfo);
	}
	
	private void solveShare(FileEntity file) {
		boolean validity = filesManager.addFile(file);
		
		String responseInfo = serializer.getShareResponse(validity);
		
		respondToClient(responseInfo);
	}
	
	private void respondToClient(String responseInfo) {
		OutputStream outputStream;
		
		try {
			outputStream = clientSocket.getOutputStream();
			
			outputStream.write(responseInfo.getBytes(), 0, responseInfo.length());
			
			outputStream.flush();
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
        System.out.println("Response done.");
	}

}
