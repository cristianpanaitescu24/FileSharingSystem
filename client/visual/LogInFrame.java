package visual;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import logic.AccountManager;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LogInFrame {

	private JFrame frame;
	private JTextField usernameText;
	private JPasswordField passwordText;
	private AccountManager accountManager;

	/**
	 * Create the application.
	 */
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LogInFrame window = new LogInFrame();
					window.frame.setVisible(true);
					
				} catch (Exception e) {
					
					e.printStackTrace();
				}
			}
		});
	}
	
	public LogInFrame() {
		
		accountManager = AccountManager.getInstance();
		
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(400, 150, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel usernameLabel = new JLabel("Username:");
		usernameLabel.setBounds(98, 49, 66, 14);
		frame.getContentPane().add(usernameLabel);
		
		JLabel passwordLabel = new JLabel("Password:");
		passwordLabel.setBounds(98, 80, 66, 14);
		frame.getContentPane().add(passwordLabel);
		
		usernameText = new JTextField();
		
		usernameText.setBounds(174, 46, 106, 20);
		frame.getContentPane().add(usernameText);
		usernameText.setColumns(10);
		
		passwordText = new JPasswordField();
		
		passwordText.setBounds(174, 77, 106, 20);
		frame.getContentPane().add(passwordText);
		passwordText.setColumns(10);
		
		JButton loginButton = new JButton("Login");
		loginButton.setBounds(171, 140, 109, 23);
		frame.getContentPane().add(loginButton);
		
		JLabel newLabel = new JLabel("New?            right now!");
		newLabel.setFont(new Font("Dialog", Font.PLAIN, 13));
		newLabel.setBounds(139, 220, 157, 31);
		frame.getContentPane().add(newLabel);
		
		JLabel signInLabel = new JLabel("Sign in");
		signInLabel.setForeground(Color.RED);
		signInLabel.setFont(new Font("Dialog", Font.PLAIN, 13));
		signInLabel.setBounds(175, 220, 46, 31);
		frame.getContentPane().add(signInLabel);
		
		JLabel invalidLabel = new JLabel("Invalid username or password!");
		invalidLabel.setBounds(120, 105, 214, 14);
		invalidLabel.setVisible(false);
		frame.getContentPane().add(invalidLabel);
		frame.setVisible(true);
		
		loginButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				String username = usernameText.getText();
				String password = String.valueOf(passwordText.getPassword());
				int portRecv = accountManager.requestLogin(username, password);
				if(portRecv < 0) {
					invalidLabel.setText("INVALID!!!");
					invalidLabel.setVisible(true);
				}
				else {
					frame.dispose();
					new ClientFrame();
	                System.out.println("Login succesfull!");
				}
					
			}
		});
		
		usernameText.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				if (e.getKeyCode() == 10)
            	{
	            	loginButton.doClick();
            	}
			}
		});
		
		passwordText.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
	            if (e.getKeyCode() == 10)
            	{
	            	loginButton.doClick();
            	}
			}
		});
		
		signInLabel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				new CreateAccountFrame();
			}
			
			@Override
			public void mouseEntered(MouseEvent e) {
				signInLabel.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 12));
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				signInLabel.setFont(new Font("Dialog", Font.PLAIN, 13));
			}
		});
	}
}
