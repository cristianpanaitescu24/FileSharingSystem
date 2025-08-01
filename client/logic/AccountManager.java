package logic;

//import client_serializer.Deserializer;
import client_serializer.Serializer;
import connection.Dealer;

public class AccountManager {

	private static AccountManager accountManager = null;
	private Dealer dealer;
	private Serializer serializer;
	private String currentUser;
//	private Deserializer deserializer;
	
	public enum CreateAccountRet {
		VALID,
		USERNAME_TOO_SHORT,
		USERMAME_CONTAINT_SPACES,
		USERNAME_ALREADY_USED,
		PASSWORD_TOO_SHORT,
		PASSWORD_CONTAINS_SPACES,
		PASSWORD_NOT_MATCH
	}
	
	private AccountManager() {
		serializer = Serializer.getInstance();
//		deserializer = Deserializer.getInstance();
		dealer = Dealer.getInstance();
	}
	
	public static AccountManager getInstance() {
		if(accountManager == null)
			accountManager = new AccountManager();
		return accountManager;
	}
	
	public String getCurrentUser() {
		return currentUser;
	}
	
	public int requestLogin(String username, String password) {
		System.out.println(username + "\n" + password);
		
		if(username.startsWith(" ") || username.isEmpty() ||
				password.startsWith(" ") || password.isEmpty())
			return -1;
		
		String requestInfo = serializer.getLoginInfo(username, password);
		
		String response = dealer.sendRequest(requestInfo);
		
		int port = Integer.parseInt(response.split(" ")[2]);

		if(port > 0) {
			dealer.setSendPort(port);
			dealer.startServerListenerThread();
		}
		return port;
	}
	
	public CreateAccountRet requestSignUp(String username, String password, String repPassword) {
		if(username.length() < 3)
			return CreateAccountRet.USERNAME_TOO_SHORT;
		else if(username.contains(" "))
			return CreateAccountRet.USERMAME_CONTAINT_SPACES;
		else if(password.length() < 3)
			return CreateAccountRet.PASSWORD_TOO_SHORT;
		else if(password.contains(" "))
			return CreateAccountRet.PASSWORD_CONTAINS_SPACES;
		else if(!password.equals(repPassword))
			return CreateAccountRet.PASSWORD_NOT_MATCH;
		
		String requestInfo = serializer.getSignUpInfo(username, password);
		
		String response = dealer.sendRequest(requestInfo);
		
		if(response.split(" ")[1].equals("false"))
			return CreateAccountRet.USERNAME_ALREADY_USED;
		else {
			currentUser = username;
			return CreateAccountRet.VALID;
		}
	}
}
