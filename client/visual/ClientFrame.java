package visual;
import java.awt.EventQueue;

import javax.swing.JFrame;

import logic.AccountManager;
import logic.DownloadsManager;
import logic.SharesManager;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ClientFrame {

	public static boolean loginDone;
	
	private JFrame frame;
	private DownloadsManager downloadsManager;
	private SharesManager sharesManager;
	private AccountManager accountManager;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the application.
	 */
	public ClientFrame() {
		initialize();
		
		downloadsManager = DownloadsManager.getInstance();
		sharesManager = SharesManager.getInstance();
		accountManager = AccountManager.getInstance();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(200, 20, 900, 600);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton downloadButton = new JButton("Download");
		downloadButton.setBounds(43, 45, 89, 23);
		frame.getContentPane().add(downloadButton);
		
		JButton shareButton = new JButton("Share");
		shareButton.setBounds(187, 45, 89, 23);
		frame.getContentPane().add(shareButton);
		
		downloadButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String filename = "D:\\ShareSystemTest\\" + accountManager.getCurrentUser() + "/downloadedFile.txt";
				downloadsManager.downloadFile("uploadedFile.txt", "user", "D:/ShareSystemTest/downloader/recv.txt");
			}
		});
		
		shareButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String filename = "D:/ShareSystemTest/user/uploadedFile.txt";
				sharesManager.shareFile(filename, "user");
			}
		});
		
	}
}
