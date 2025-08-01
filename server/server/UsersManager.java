package server;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class UsersManager {
	private static UsersManager usersManager = null;
	
	private static final String USERS_DATABASE_FILE = "server/database/clients.txt";
	private static final int LOWER_PORT = 13350;
	private static final int HIGHER_PORT = 13400;
	
	private ArrayList<UserEntity> usersList;
	private ArrayList<PortEntity> portsList;
	
	private UsersManager() {
		usersList = new ArrayList<UserEntity>();
		portsList= new ArrayList<PortEntity>();
		for(int port = LOWER_PORT ; port < HIGHER_PORT ; port++)
			portsList.add(new PortEntity(port));
		// Open the file
		FileInputStream fstream;
		try {
			fstream = new FileInputStream(USERS_DATABASE_FILE);
			
			BufferedReader br = new BufferedReader(new InputStreamReader(fstream));

			String strLine;

			//Read File Line By Line
			while ((strLine = br.readLine()) != null)   {
			  // Print the content on the console
			  System.out.println (strLine);
			  
			  String[] split = strLine.split(" ");
			  usersList.add(new UserEntity(split[0], split[1]));
			}

			//Close the input stream
			br.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static UsersManager getInstance() {
		if(usersManager == null)
			usersManager = new UsersManager();
		return usersManager;
	}
	
	public void saveData() {
		PrintWriter writer;
		try {
			writer = new PrintWriter(USERS_DATABASE_FILE, "UTF-8");
			for(UserEntity user : usersList)
				writer.println(user.getUserName() + " " + user.getPassword());
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public int AutentificateUser(UserEntity userEntity) {
		int port = CheckUserValidity(userEntity);
		return port;
	}
	
	public boolean CreateUser(UserEntity userEntity) {
		for(UserEntity user : usersList) {
			if(user.getUserName().equals(userEntity.getUserName()))
				return false;
		}
		
		usersList.add(userEntity);
		return true;
	}
	
	private int CheckUserValidity(UserEntity userEntity) {
		
		for(UserEntity user : usersList) {
			if(user.getUserName().equals(userEntity.getUserName()) &&
					user.getPassword().equals(userEntity.getPassword())) {
				user.setOnline(true);
				int port = getFirstUnusedPort();
				user.setPort(port);
				
				// TODO disconect user from server (setOnline(false))
				return port;				
			}
		}
		
		return -1;
	}
	
	public int getUserPortByName(String username) {
		for(UserEntity user : usersList) {
			if(user.getUserName().equals(username))
				return user.getPort();
		}
		return -1;
	}
	
	private int getFirstUnusedPort() {
		for(PortEntity port : portsList) {
			if(!port.isUsed()) {
				port.setUsed(true);
				return port.getValue();
			}
				
		}
		return -1;
	}
}
