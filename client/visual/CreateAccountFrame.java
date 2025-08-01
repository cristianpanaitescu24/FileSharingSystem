package visual;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import logic.AccountManager;
import logic.AccountManager.CreateAccountRet;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class CreateAccountFrame {

	private JFrame frame;
	private JTextField usernameText;
	private JTextField passwordText;
	private JTextField repPasswordText;
	private AccountManager accountManager;

	/**
	 * Create the application.
	 */
	public CreateAccountFrame() {
		
		accountManager = AccountManager.getInstance();
		
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setAlwaysOnTop(true);
		frame.setBounds(450, 170, 350, 240);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Username:");
		lblNewLabel.setBounds(22, 26, 85, 14);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(22, 71, 85, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Repeat Password");
		lblNewLabel_2.setBounds(22, 115, 97, 14);
		frame.getContentPane().add(lblNewLabel_2);
		
		usernameText = new JTextField();
		usernameText.setBounds(129, 23, 119, 20);
		frame.getContentPane().add(usernameText);
		usernameText.setColumns(10);
		
		passwordText = new JTextField();
		passwordText.setBounds(129, 68, 119, 20);
		frame.getContentPane().add(passwordText);
		passwordText.setColumns(10);
		
		repPasswordText = new JTextField();
		repPasswordText.setBounds(129, 112, 119, 20);
		frame.getContentPane().add(repPasswordText);
		repPasswordText.setColumns(10);
		
		JButton submitButton = new JButton("Submit");
		submitButton.setBounds(101, 168, 111, 23);
		frame.getContentPane().add(submitButton);
		
		JLabel errorLabel3 = new JLabel("Password doesn't match");
		errorLabel3.setForeground(Color.RED);
		errorLabel3.setBounds(129, 132, 165, 14);
		errorLabel3.setVisible(false);
		frame.getContentPane().add(errorLabel3);
		
		JLabel errorLabel2 = new JLabel("Password too short.");
		errorLabel2.setForeground(Color.RED);
		errorLabel2.setBounds(129, 88, 195, 14);
		errorLabel2.setVisible(false);
		frame.getContentPane().add(errorLabel2);
		
		JLabel errorLabel1 = new JLabel("Username too short.");
		errorLabel1.setForeground(Color.RED);
		errorLabel1.setBounds(129, 43, 195, 14);
		errorLabel1.setVisible(false);
		frame.getContentPane().add(errorLabel1);
		
		frame.setVisible(true);
		
		submitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				System.out.println("clicked");
				String username = usernameText.getText();
				String password = passwordText.getText();
				String repPassword = repPasswordText.getText();
				
				CreateAccountRet respons = accountManager.requestSignUp(username, password, repPassword);
				
				errorLabel1.setVisible(false);
				errorLabel2.setVisible(false);
				errorLabel3.setVisible(false);
				
				switch(respons) {
				case USERMAME_CONTAINT_SPACES:
					errorLabel1.setText("Username can't contain spaces.");
					errorLabel1.setVisible(true);
					break;
				case USERNAME_TOO_SHORT:
					errorLabel1.setText("Username too short.");
					errorLabel1.setVisible(true);
					break;
				case USERNAME_ALREADY_USED:
					errorLabel1.setText("Username already used.");
					errorLabel1.setVisible(true);
					break;
				case PASSWORD_CONTAINS_SPACES:
					errorLabel2.setText("Password can't contain spaces.");
					errorLabel2.setVisible(true);
					break;
				case PASSWORD_TOO_SHORT:
					errorLabel2.setText("Password too short.");
					errorLabel2.setVisible(true);
					break;
				case PASSWORD_NOT_MATCH:
					//errorLabel3.setText("Username can't contain spaces.");
					errorLabel3.setVisible(true);
					break;
				case VALID:
					frame.dispose();
					break;
					
				}
			}
		});
		
		usernameText.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				if (e.getKeyCode() == 10)
            	{
	            	submitButton.doClick();
            	}
			}
		});
		
		passwordText.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
	            if (e.getKeyCode() == 10)
            	{
	            	submitButton.doClick();
            	}
			}
		});
		
		repPasswordText.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
	            if (e.getKeyCode() == 10)
            	{
	            	submitButton.doClick();
            	}
			}
		});
	}
}
