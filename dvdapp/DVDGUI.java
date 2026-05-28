package dvdapp;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import java.io.*;
/**
 *  This class is an implementation of DVDUserInterface
 *  that uses JOptionPane to display the menu of command choices. 
 */

public class DVDGUI implements DVDUserInterface {
	private String filename; // store filename
	private DVDCollection dvdlist; // DVD collection
	private String[] dvdStringArray; // String array of DVD collection
	private String numdvds;
	private String[] dvdTitles; // DVD titles only
	private JPanel mainPanel; // 
	private JPanel subPanel1; // holds scrollerPanel for DefaultListModel + JList
	private JPanel scrollerPanel; // holds scroller + DefaultListModel + JList
	private JPanel subPanel2; // holds data Panel
	private JPanel imagePanel; // holds image icon label
	private JPanel dataPanel; // holds DVD data
	private DefaultListModel<String> listModel; // holds DVD collection obj
	private JList<String> dvdJList; // displays DVD collection
	private JLabel numDvdsLabel; // display num of DVDs
	private JTextField statusField; // display selected DVD data
	private JButton clearButton; // clear button 
	private ImageIcon defaultImageIcon; // holds default imageIcon to be reusable
	private ImageIcon currentImageIcon; // hold current image icon
	private JLabel imageIconLabel; // used to display image icon

	// Define modern colors
	private final Color BACKGROUND_DARK = new Color(34, 40, 49);
	private final Color BACKGROUND_LIGHT = new Color(57, 62, 70);
	private final Color FOREGROUND_LIGHT = new Color(238, 238, 238);
	private final Color ACCENT_COLOR = new Color(0, 173, 181); // Teal accent

	public DVDGUI(DVDCollection dl) {
		this.dvdlist = dl;
		// Initialize the default icon
		this.defaultImageIcon = new ImageIcon("images/MOVIE_ICON.png");
		Image scaledIcon = defaultImageIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
		this.defaultImageIcon = new ImageIcon(scaledIcon);
	}
	
	
	public void processCommands() {
		getFile();	
		String[] commands = {
			"LoadFile",
//			"Load Images",
			"Add/Modify DVD",
			"Remove DVD",
			"Get DVDs By Rating",
			"Get Total Running Time",
			"Exit and Save"
		};
		
		int choice;
		
		do {
			// JOptionPane.showOptionalDialog is a static method of OptionPane class
			// Quickly creates, displays, and manages a dialog box with a custom set of buttons (options)
			parseDVDListToString();

			// For a modern look, customize JOptionPane's background slightly
			UIManager.put("OptionPane.background", BACKGROUND_DARK);
			UIManager.put("Panel.background", BACKGROUND_DARK);
			UIManager.put("OptionPane.messageForeground", FOREGROUND_LIGHT);
			UIManager.put("Button.background", ACCENT_COLOR);
			UIManager.put("Button.foreground", FOREGROUND_LIGHT);
			UIManager.put("Button.border", BorderFactory.createLineBorder(ACCENT_COLOR, 2));
			UIManager.put("Button.font",  new Font("Segoe UI", Font.BOLD, 14));
			
			UIManager.put("TextField.background", FOREGROUND_LIGHT);
			UIManager.put("TextField.foreground", BACKGROUND_DARK);
			UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 14));
			UIManager.put("Label.foreground", FOREGROUND_LIGHT);
			
			choice = JOptionPane.showOptionDialog(
				 null, 								// 1. parentComponent - dialog will be centered on the screen
				 DVDDisplayPanel(),			 		// 2. message - text displayed inside the dialog box
				 "DVD Collection Management System",// 3. title - text displayed in the title bar of the dialog window
				 JOptionPane.YES_NO_CANCEL_OPTION, 	// 4. optionType - 
				 JOptionPane.PLAIN_MESSAGE, 		// 5. messageType - plain message for a cleaner look
				 null, 								// 6. icon - uses default icon based on the messageType. Can pass an actual Icon object here for a custom icon
				 commands,							// 7. options - array of objects (usually Strings) that will be used to create the buttons. Dialog will create a button for each String in the commands array
				 commands[commands.length - 1]);	// 8. initialValue - initial button will have focus on it ('Exit & Save' in this case)
			
			// Resetting JOptionPane Look and Feel to avoid affecting standard dialogs too much
			UIManager.put("OptionPane.background", null);
			UIManager.put("Panel.background", null);
			UIManager.put("OptionPane.messageForeground", null);
			UIManager.put("Button.background", null);
			UIManager.put("Button.foreground", null);

			switch (choice) {
				case 0: loadDVDFile(); break;
			 	case 1: doAddOrModifyDVD(); break;
			 	case 2: doRemoveDVD(); break;
			 	case 3: doGetDVDsByRating(); break;
			 	case 4: doGetTotalRunningTime(); break;
			 	case 5: doSave(); break;
			 	default:  // do nothing
			}
		} while (choice != commands.length-1);
		System.exit(0);
	}

	// Allow user to enter filename
	private void getFile() {
		this.filename = JOptionPane.showInputDialog("Enter filename");
		if (this.filename == null) {
			return;
		}
		this.filename = this.filename.trim();
		this.dvdlist.loadData(this.filename);
	}
	
	// Use dvdlist.toString() to parse the necessary data to display on GUI
	private void parseDVDListToString() {
		this.dvdStringArray = this.dvdlist.toString().split("\n");
		this.numdvds = String.valueOf(this.dvdStringArray.length);
		this.dvdTitles = new String[this.dvdStringArray.length];
		for (int i = 0; i < this.dvdStringArray.length; ++i) {
			String[] parts = this.dvdStringArray[i].split(",");
			this.dvdTitles[i] = parts[0];
		}
	}
	
	// Creates main GUI panel of application
	private JPanel DVDDisplayPanel() {
		
		// Main panel setup (dark background)
		this.mainPanel = new JPanel();
		this.mainPanel.setLayout(new BoxLayout(this.mainPanel, BoxLayout.Y_AXIS));
		this.mainPanel.setBackground(BACKGROUND_DARK);
		this.mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10)); // Add padding
		
		// Sub Panel 1 for JList (dark background)
		this.subPanel1 = new JPanel();
		this.subPanel1.setBackground(BACKGROUND_DARK);
		
		// Sub Panel 2 for Image and Data (dark background)
		this.subPanel2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
		this.subPanel2.setBackground(BACKGROUND_DARK);

		// Scroller Panel
		this.scrollerPanel = new JPanel();
		this.scrollerPanel.setBackground(BACKGROUND_DARK);

		// Create DVD collection Obj (List Model)
		this.listModel = new DefaultListModel<>();
		for (int i = 0; i < this.dvdTitles.length; ++i) {
			this.listModel.add(i, this.dvdTitles[i]);
		}
		
		// Display DVD collection Obj (JList)
		this.dvdJList = new JList<>(this.listModel);
		this.dvdJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		this.dvdJList.setFont(new Font("Segoe UI", Font.PLAIN, 16)); // Modern font
		this.dvdJList.setBackground(BACKGROUND_LIGHT);
		this.dvdJList.setForeground(FOREGROUND_LIGHT);
		// Style selected item
		this.dvdJList.setSelectionBackground(ACCENT_COLOR); 
		this.dvdJList.setSelectionForeground(BACKGROUND_DARK);
		
		// Display DVD collection as scroller
		JScrollPane listScroller = new JScrollPane(this.dvdJList);
		listScroller.setPreferredSize(new Dimension(500, 300)); // Adjusted width for better look
		listScroller.setBorder(BorderFactory.createLineBorder(ACCENT_COLOR, 1)); // Thin accent border
		
		// Image panel holds DVD cover images
		this.imagePanel = new JPanel();
		this.imagePanel.setBackground(BACKGROUND_DARK);
		
		// Data panel holds data of DVD
		this.dataPanel = new JPanel();
		this.dataPanel.setLayout(new BoxLayout(this.dataPanel, BoxLayout.Y_AXIS));
		this.dataPanel.setBackground(BACKGROUND_LIGHT); // Lighter shade for contrast
		this.dataPanel.setBorder(new EmptyBorder(15, 15, 15, 15)); // Add padding

		// Set DVD Icon
		if (this.defaultImageIcon == null) {
			this.defaultImageIcon = new ImageIcon("images/MOIVE_ICON.png");
			Image scaledIcon = defaultImageIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
			this.defaultImageIcon = new ImageIcon(scaledIcon);
		}
		
		this.imageIconLabel = new JLabel(this.defaultImageIcon);
		this.imageIconLabel.setBorder(BorderFactory.createLineBorder(ACCENT_COLOR, 3)); // Accent border for image
		
		// Num of DVDs in collection label
		this.numDvdsLabel = new JLabel("Number of DVDs: " + String.valueOf(this.numdvds));
		this.numDvdsLabel.setForeground(FOREGROUND_LIGHT);
		this.numDvdsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
		this.numDvdsLabel.setAlignmentX(Component.LEFT_ALIGNMENT); // Align left in BoxLayout

		// Display DVD data (Status Field)
		this.statusField = new JTextField();
		this.statusField.setEditable(false);
		this.statusField.setPreferredSize(new Dimension(300, 30));
		this.statusField.setMinimumSize(new Dimension(300, 30));
		this.statusField.setMaximumSize(new Dimension(Short.MAX_VALUE, 30));
		this.statusField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		this.statusField.setBackground(BACKGROUND_DARK);
		this.statusField.setForeground(ACCENT_COLOR); // Use accent color for status text
		this.statusField.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(ACCENT_COLOR.darker(), 1),
			new EmptyBorder(5, 5, 5, 5)
		));
		this.statusField.setAlignmentX(Component.LEFT_ALIGNMENT); // Align left in BoxLayout
		
		// List Listener to update selected DVD & display data
		this.dvdJList.addListSelectionListener(new ListSelectionListener() {
		@Override
		public void valueChanged(ListSelectionEvent e) {
			if (!e.getValueIsAdjusting()) {
				ImageIcon newIcon;
				if (dvdJList.isSelectionEmpty()) {
					statusField.setText("No selection");
					newIcon = defaultImageIcon;
				} else {
					int selectedIndex = dvdJList.getSelectedIndex();
					statusField.setText("Selected: " + dvdStringArray[selectedIndex]);
					newIcon = new ImageIcon(createIconString(selectedIndex));
					Image scaledIcon = newIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
					newIcon = new ImageIcon(scaledIcon);
				}
				currentImageIcon = newIcon;
				imageIconLabel.setIcon(currentImageIcon);
			}
		}
		});
		
		// Clear button + action listener (modern style)
		this.clearButton = new JButton("Clear Selection");
		this.clearButton.setBackground(ACCENT_COLOR);
		this.clearButton.setForeground(FOREGROUND_LIGHT);
		this.clearButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
		this.clearButton.setFocusPainted(false);
		this.clearButton.setBorderPainted(true);
		this.clearButton.setOpaque(true);
		this.clearButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
		this.clearButton.setAlignmentX(Component.LEFT_ALIGNMENT);
//		this.clearButton.setFocusPainted(false); // Remove focus border
//		this.clearButton.setAlignmentX(Component.LEFT_ALIGNMENT); // Align left in BoxLayout
		
		this.clearButton.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseEntered(java.awt.event.MouseEvent evt) {
				clearButton.setBackground(ACCENT_COLOR.brighter());
				clearButton.setForeground(FOREGROUND_LIGHT.darker());
			}
			public void mouseExited(java.awt.event.MouseEvent evt) {
				clearButton.setBackground(ACCENT_COLOR);
				clearButton.setForeground(FOREGROUND_LIGHT);
			}
		});
		
		clearButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dvdJList.clearSelection();
			}
		});
		
		// Add individual panels to sub panels to be added to main panel
		this.scrollerPanel.add(listScroller);
		this.imagePanel.add(this.imageIconLabel);
		
		// Add status/button/count components with spacing
		this.dataPanel.add(this.numDvdsLabel);
		this.dataPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Spacing
		this.dataPanel.add(this.statusField);
		this.dataPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Spacing
		this.dataPanel.add(this.clearButton);
		
		this.subPanel2.add(this.imagePanel);
		this.subPanel2.add(this.dataPanel);
		
		this.subPanel1.add(this.scrollerPanel);
		
		this.mainPanel.add(this.subPanel1);
		this.mainPanel.add(this.subPanel2);
		
		// Removed the heavy gray borders for a cleaner look
		// this.subPanel1.setBorder(lineBorder); 
		// this.imageIconLabel.setBorder(lineBorder); 
		// this.dataPanel.setBorder(lineBorder); 
		// this.subPanel2.setBorder(lineBorder); 
		
		
		return this.mainPanel;
	}
	
	// Function for loading a new DVD file
	private void loadDVDFile() {
		// Make Image Icon stock dvd file after loading new file
		ImageIcon newIcon = new ImageIcon("images/MOVIE_ICON.png");
		Image scaledIcon = newIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
		newIcon = new ImageIcon(scaledIcon);
		this.defaultImageIcon = newIcon;
		this.imageIconLabel.setIcon(defaultImageIcon);
		
		// Save file before loading new file
		this.dvdlist.save();
		this.dvdlist = new DVDCollection();
		
		// Get new file to load
		String newFilename = JOptionPane.showInputDialog("Enter filename");
		if (newFilename == null || newFilename.isEmpty()) {
			this.dvdlist.loadData(this.filename);
			return;
		}
		this.filename = newFilename.trim();
		this.dvdlist.loadData(this.filename);
	}
	
	// Create image filename to search in images directory
	private String createIconString(int selectedIndex) {
		final String imageDir = "images/";		
		String title = this.dvdTitles[selectedIndex];
		final String targetFileName;
		if (title.contains(" ")) {
			String[] dvdTitleParts = title.split(" ");
			String cleanedTitle = String.join("_", dvdTitleParts);
			targetFileName = cleanedTitle + ".png";
		} else {
			targetFileName = title + ".png";
		}
		final String finalFilePath = imageDir + targetFileName;
		System.out.println("Searching for file: " + targetFileName);
		File folder = new File(imageDir);
		FilenameFilter nameFilter = (dir, name)->name.equals(targetFileName);
		File[] foundFiles = folder.listFiles(nameFilter);
		if (foundFiles != null && foundFiles.length > 0) {
			return finalFilePath;
		} else {
			return "images/MOVIE_ICON.png";
		}
	}
	
	// Function to add or modify DVD depending on selection and display new panels to get data input
	private void doAddOrModifyDVD() {
		// Modernizing the look of the input panel slightly
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(0, 2, 5, 5)); // 0 rows, 2 columns, with spacing
		panel.setBackground(BACKGROUND_LIGHT);
		
		JTextField titleField = new JTextField(10);
		JTextField ratingField = new JTextField(10);
		JTextField runtimeField = new JTextField(10);
		
		JLabel titleLabel = new JLabel("Name: ", JLabel.RIGHT);
		JLabel ratingLabel = new JLabel("Rating: ", JLabel.RIGHT);
		JLabel runtimeLabel = new JLabel("Running Time: ", JLabel.RIGHT);
		
		titleLabel.setForeground(FOREGROUND_LIGHT);
		ratingLabel.setForeground(FOREGROUND_LIGHT);
		runtimeLabel.setForeground(FOREGROUND_LIGHT);
		
		// Set background for text fields
		titleField.setBackground(FOREGROUND_LIGHT);
		ratingField.setBackground(FOREGROUND_LIGHT);
		runtimeField.setBackground(FOREGROUND_LIGHT);

		if (this.dvdJList.isSelectionEmpty()) {
			panel.add(titleLabel);
			panel.add(titleField);
			panel.add(ratingLabel);
			panel.add(ratingField);
			panel.add(runtimeLabel);
			panel.add(runtimeField);
			
			int result = JOptionPane.showConfirmDialog(null, panel, "Enter new DVD values", JOptionPane.OK_CANCEL_OPTION);
			if (result == JOptionPane.OK_OPTION) {
				String title = titleField.getText();
				String rating = ratingField.getText();
				String runtime = runtimeField.getText();
				this.dvdlist.addOrModifyDVD(title, rating, runtime);
			}
		} else {
			int selectedIndex = this.dvdJList.getSelectedIndex();
			String dvdInfo = this.dvdStringArray[selectedIndex];
			
			JLabel oldInfoLabel = new JLabel("Old DVD info: ", JLabel.RIGHT);
			oldInfoLabel.setForeground(FOREGROUND_LIGHT);

			JLabel oldInfoValue = new JLabel(dvdInfo, JLabel.LEFT);
			oldInfoValue.setForeground(ACCENT_COLOR);

			panel.add(oldInfoLabel);
			panel.add(oldInfoValue);
			panel.add(ratingLabel);
			panel.add(ratingField);
			panel.add(runtimeLabel);
			panel.add(runtimeField);
			
			int result = JOptionPane.showConfirmDialog(null, panel, "Enter new values", JOptionPane.OK_CANCEL_OPTION);
			if (result == JOptionPane.OK_OPTION) {
				String[] parts = dvdInfo.split(",");
				String title = parts[0];
				String rating = ratingField.getText();
				String runtime = runtimeField.getText();
				if (rating == null || rating.isEmpty()) {
					String[] dvdparts = this.dvdStringArray[selectedIndex].split(",");
					rating = dvdparts[1];
				}
				if (runtime == null || runtime.isEmpty()) {
					String[] dvdparts = this.dvdStringArray[selectedIndex].split(",");
					runtime = dvdparts[2];
				}
				this.dvdlist.addOrModifyDVD(title, rating, runtime);
			}
		}
	}
	
	// Function to open panels for DVD removal by name or selection
	private void doRemoveDVD() {
		// Modernizing the look of the input panel slightly
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		panel.setBackground(BACKGROUND_LIGHT);
		
		JTextField titleField = new JTextField(10);
		JLabel titleLabel = new JLabel("DVD Title: ", JLabel.RIGHT);
		titleLabel.setForeground(FOREGROUND_LIGHT);
		titleField.setBackground(FOREGROUND_LIGHT);

		if (this.dvdJList.isSelectionEmpty()) {
			panel.add(titleLabel);
			panel.add(titleField);
			int result = JOptionPane.showConfirmDialog(null, panel, "Enter DVD Title to Delete DVD", JOptionPane.OK_CANCEL_OPTION);
			if (result == JOptionPane.OK_OPTION) {
				String title = titleField.getText();
				if (title == null || title.isEmpty()) {
					JOptionPane.showMessageDialog(null, title + " not found.");
					return;
				}
				this.dvdlist.removeDVD(titleField.getText());
			}
		} else {
			int selectedIndex = this.dvdJList.getSelectedIndex();
			String title = this.dvdTitles[selectedIndex];
			if (title == null || title.isEmpty()) {
				JOptionPane.showMessageDialog(null, title + " not found.");
				return;
			}
			this.dvdlist.removeDVD(title);
		}
	}
	
	// Open new panel to get user input for which DVD rating user wants as a collection
	private void doGetDVDsByRating() {
		// Request the rating
		String rating = JOptionPane.showInputDialog("Enter rating (G, PG, PG-13, R)");
		if (rating == null) {
			return;		// dialog was cancelled
		}
		rating = rating.toUpperCase();
		
		String results = dvdlist.getDVDsByRating(rating);
		JOptionPane.showMessageDialog(null, "DVDs rated " + rating + ":\n" + results, "DVD by Rating", JOptionPane.INFORMATION_MESSAGE);
	
	}
	
	// Return total running time for entire DVD collection
	private void doGetTotalRunningTime() {
		int total = dvdlist.getTotalRunningTime();
		JOptionPane.showMessageDialog(null, "Total Run Time: " + total + " mins", "Runtime", JOptionPane.PLAIN_MESSAGE);
	}
	
	// Save and exit panel
	private void doSave() {		
		dvdlist.save();
	}		
}


/* 
 * package dvdapp;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import java.io.*;

//  This class is an implementation of DVDUserInterface
//  that uses JOptionPane to display the menu of command choices. 


public class DVDGUI implements DVDUserInterface {
	private String filename; // store filename
	private DVDCollection dvdlist; // DVD collection
	private String[] dvdStringArray; // String array of DVD collection
	private String numdvds; 
	private String[] dvdTitles; // DVD titles only
	private JPanel mainPanel; // 
	private JPanel subPanel1; // holds scrollerPanel for DefaultListModel + JList
	private JPanel scrollerPanel; // holds scroller + DefaultListModel + JList
	private JPanel subPanel2; // holds data Panel
	private JPanel imagePanel; // holds image icon label
	private JPanel dataPanel; // holds DVD data
	private DefaultListModel<String> listModel; // holds DVD collection obj
	private JList<String> dvdJList; // displays DVD collection
	private JLabel numDvdsLabel; // display num of DVDs
	private JTextField statusField; // display selected DVD data
	private JButton clearButton; // clear button 
	private ImageIcon defaultImageIcon; // holds default imageIcon to be reusable
	private ImageIcon currentImageIcon; // hold current image icon
	private JLabel imageIconLabel; // used to display image icon
	
	public DVDGUI(DVDCollection dl) {
		this.dvdlist = dl;
		this.defaultImageIcon = new ImageIcon("images/MOVIE_ICON.png");
   		Image scaledIcon = defaultImageIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
   		this.defaultImageIcon = new ImageIcon(scaledIcon);
	}
	 
	public void processCommands() {
		getFile();	
		String[] commands = {
			"LoadFile",
//			"Load Images",
			"Add/Modify DVD",
			"Remove DVD",
			"Get DVDs By Rating",
			"Get Total Running Time",
			"Exit and Save"
		};
	 
		int choice;
		
		do {
			// JOptionPane.showOptionalDialog is a static method of OptionPane class
			// Quickly creates, displays, and manages a dialog box with a custom set of buttons (options)
			parseDVDListToString();
			choice = JOptionPane.showOptionDialog(
				 null, 								// 1. parentComponent - dialog will be centered on the screen
				 DVDDisplayPanel(),			 		// 2. message - text displayed inside the dialog box
				 "DVD Collection", 					// 3. title - text displayed in the title bar of the dialog window
				 JOptionPane.YES_NO_CANCEL_OPTION, 	// 4. optionType - 
				 JOptionPane.QUESTION_MESSAGE, 		// 5. messageType - determines icon displayed next to the message
				 null, 								// 6. icon - uses default icon based on the messageType. Can pass an actual Icon object here for a custom icon
				 commands,							// 7. options - array of objects (usually Strings) that will be used to create the buttons. Dialog will create a button for each String in the commands array
				 commands[commands.length - 1]);	// 8. initialValue - initial button will have focus on it ('Exit & Save' in this case)
			switch (choice) {
				case 0: loadDVDFile(); break;
			 	case 1: doAddOrModifyDVD(); break;
			 	case 2: doRemoveDVD(); break;
			 	case 3: doGetDVDsByRating(); break;
			 	case 4: doGetTotalRunningTime(); break;
			 	case 5: doSave(); break;
			 	default:  // do nothing
			}
				 
		} while (choice != commands.length-1);
		System.exit(0);
	}

	// Allow user to enter filename
	private void getFile() {
		this.filename = JOptionPane.showInputDialog("Enter filename");
		if (this.filename == null) {
			return;
		}
		this.filename = this.filename.trim();
		this.dvdlist.loadData(this.filename);
	}
	 
	// Use dvdlist.toString() to parse the necessary data to display on GUI
	private void parseDVDListToString() {
		this.dvdStringArray = this.dvdlist.toString().split("\n");
		this.numdvds = String.valueOf(this.dvdStringArray.length);
		this.dvdTitles = new String[this.dvdStringArray.length];
		for (int i = 0; i < this.dvdStringArray.length; ++i) {
			String[] parts = this.dvdStringArray[i].split(",");
			this.dvdTitles[i] = parts[0];
		}
	}
	
	// Creates main GUI panel of application
	private JPanel DVDDisplayPanel() {
		
		// Main panel to hold sub panels
		this.mainPanel = new JPanel();
		this.mainPanel.setLayout(new BoxLayout(this.mainPanel, BoxLayout.Y_AXIS));
		
		// Sub Panel to hold Icon & DVD Data
		this.subPanel1 = new JPanel();
		
		this.subPanel2 = new JPanel(new FlowLayout());
		
		this.scrollerPanel = new JPanel();
		// Create DVD collection Obj
		this.listModel = new DefaultListModel<>();
		for (int i = 0; i < this.dvdTitles.length; ++i) {
			this.listModel.add(i, this.dvdTitles[i]);
		}
		
		// Display DVD collection Obj
		this.dvdJList = new JList<>(this.listModel);
		this.dvdJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		
		
		// Display DVD collection as scroller
		JScrollPane listScroller = new JScrollPane(this.dvdJList);
		listScroller.setPreferredSize(new Dimension(1200, 300));
		
		// Image panel holds DVD cover images
		this.imagePanel = new JPanel();
		
		// Data panel holds data of DVD
		this.dataPanel = new JPanel();
		this.dataPanel.setLayout(new BoxLayout(this.dataPanel, BoxLayout.Y_AXIS));
		
		// Set DVD Icon
		if (this.defaultImageIcon == null) {
			this.defaultImageIcon = new ImageIcon("images/MOIVE_ICON.png");
			Image scaledIcon = defaultImageIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
			this.defaultImageIcon = new ImageIcon(scaledIcon);
		}
		
		this.imageIconLabel = new JLabel(this.defaultImageIcon);
		
		// Num of DVDs in collection
		this.numDvdsLabel = new JLabel("Number of DVDs: " + String.valueOf(this.numdvds));
		
		// Display DVD data
		this.statusField = new JTextField();
		this.statusField.setEditable(false);
		this.statusField.setPreferredSize(new Dimension(600, 30));
		
		// List Listener to update selected DVD & display data
		this.dvdJList.addListSelectionListener(new ListSelectionListener() {
		@Override
		public void valueChanged(ListSelectionEvent e) {
			if (!e.getValueIsAdjusting()) {
				ImageIcon newIcon;
				if (dvdJList.isSelectionEmpty()) {
					statusField.setText("No selection");
					newIcon = defaultImageIcon;
				} else {
					int selectedIndex = dvdJList.getSelectedIndex();
					statusField.setText("Selected: " + dvdStringArray[selectedIndex]);
					newIcon = new ImageIcon(createIconString(selectedIndex));
					Image scaledIcon = newIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
					newIcon = new ImageIcon(scaledIcon);
				}
				currentImageIcon = newIcon;
				imageIconLabel.setIcon(currentImageIcon);
			}
		}
		});
		
		// Clear button + action listener to clear selection and data from screen
		this.clearButton = new JButton("Clear Selection");
		clearButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dvdJList.clearSelection();
			}
		});
		
		// Add individual panels to sub panels to be added to main panel
		this.scrollerPanel.add(listScroller);
		this.imagePanel.add(this.imageIconLabel);
		
		this.dataPanel.add(this.numDvdsLabel);
		this.dataPanel.add(this.statusField);
		this.dataPanel.add(this.clearButton);
		
		this.subPanel2.add(this.imagePanel);
		this.subPanel2.add(this.dataPanel);
		
		this.subPanel1.add(this.scrollerPanel);
		
		this.mainPanel.add(this.subPanel1);
		this.mainPanel.add(this.subPanel2);
		
		Border lineBorder = BorderFactory.createLineBorder(Color.gray, 3);
		
		this.subPanel1.setBorder(lineBorder); 
		this.imageIconLabel.setBorder(lineBorder); 
		this.dataPanel.setBorder(lineBorder); 
		this.subPanel2.setBorder(lineBorder); 
		
		
		return this.mainPanel;
	}
	
	// Function for loading a new DVD file
	private void loadDVDFile() {
		// Make Image Icon stock dvd file after loading new file
		ImageIcon newIcon = new ImageIcon("images/MOVIE_ICON.png");
		Image scaledIcon = newIcon.getImage().getScaledInstance(256, 256, Image.SCALE_SMOOTH);
		newIcon = new ImageIcon(scaledIcon);
		this.defaultImageIcon = newIcon;
		this.imageIconLabel.setIcon(defaultImageIcon);
		
		// Save file before loading new file
		this.dvdlist.save();
		this.dvdlist = new DVDCollection();
		
		// Get new file to load
		String newFilename = JOptionPane.showInputDialog("Enter filename");
		if (newFilename == null || newFilename.isEmpty()) {
			this.dvdlist.loadData(this.filename);
			return;
		}
		this.filename = newFilename.trim();
		this.dvdlist.loadData(this.filename);
	}
	
	// Create image filename to search in images directory
	private String createIconString(int selectedIndex) {
		final String imageDir = "images/";		
		String title = this.dvdTitles[selectedIndex];
		final String targetFileName;
		if (title.contains(" ")) {
			String[] dvdTitleParts = title.split(" ");
			String cleanedTitle = String.join("_", dvdTitleParts);
			targetFileName = cleanedTitle + ".png";
		} else {
			targetFileName = title + ".png";
		}
		final String finalFilePath = imageDir + targetFileName;
		System.out.println("Searching for file: " + targetFileName);
		File folder = new File(imageDir);
		FilenameFilter nameFilter = (dir, name)->name.equals(targetFileName);
		File[] foundFiles = folder.listFiles(nameFilter);
		if (foundFiles != null && foundFiles.length > 0) {
			return finalFilePath;
		} else {
			return "images/MOVIE_ICON.png";
		}
	}
	
	// Function to add or modify DVD depending on selection and display new panels to get data input
	private void doAddOrModifyDVD() {
		if (this.dvdJList.isSelectionEmpty()) {
			JTextField titleField = new JTextField(10);
			JTextField ratingField = new JTextField(10);
			JTextField runtimeField = new JTextField(10);
			
			JPanel panel = new JPanel(new GridLayout(3, 2));
			panel.add(new JLabel("Name: ", JLabel.RIGHT));
			panel.add(titleField);
			panel.add(new JLabel("Rating: ", JLabel.RIGHT));
			panel.add(ratingField);
			panel.add(new JLabel("Running Time: ", JLabel.RIGHT));
			panel.add(runtimeField);
			int result = JOptionPane.showConfirmDialog(null, panel, "Enter new DVD values", JOptionPane.OK_CANCEL_OPTION);
			if (result == JOptionPane.OK_OPTION) {
				String title = titleField.getText();
				String rating = ratingField.getText();
				String runtime = runtimeField.getText();
				this.dvdlist.addOrModifyDVD(title, rating, runtime);
			}
		} else {
			int selectedIndex = this.dvdJList.getSelectedIndex();
			String dvdInfo = this.dvdStringArray[selectedIndex];
			JTextField ratingField = new JTextField(10);
			JTextField runtimeField = new JTextField(10);
			
			JPanel panel = new JPanel(new GridLayout(4, 2));
			panel.add(new JLabel("Old DVD info: ", JLabel.RIGHT));
			panel.add(new JLabel(dvdInfo, JLabel.LEFT));
			panel.add(new JLabel("New Rating: ", JLabel.RIGHT));
			panel.add(ratingField);
			panel.add(new JLabel("New runtime: ", JLabel.RIGHT));
			panel.add(runtimeField);
			int result = JOptionPane.showConfirmDialog(null, panel, "Enter new values", JOptionPane.OK_CANCEL_OPTION);
			if (result == JOptionPane.OK_OPTION) {
				String[] parts = dvdInfo.split(",");
				String title = parts[0];
				String rating = ratingField.getText();
				String runtime = runtimeField.getText();
				if (rating == null || rating.isEmpty()) {
					String[] dvdparts = this.dvdStringArray[selectedIndex].split(",");
					rating = dvdparts[1];
				}
				if (runtime == null || runtime.isEmpty()) {
					String[] dvdparts = this.dvdStringArray[selectedIndex].split(",");
					runtime = dvdparts[2];
				}
				this.dvdlist.addOrModifyDVD(title, rating, runtime);
			}
		}
	}
	
	// Function to open panels for DVD removal by name or selection
	private void doRemoveDVD() {
		if (this.dvdJList.isSelectionEmpty()) {
			JTextField titleField = new JTextField(10);
			JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panel.add(new JLabel("DVD Title: ", JLabel.RIGHT));
			panel.add(titleField);
			int result = JOptionPane.showConfirmDialog(null, panel, "Enter DVD Title to Delete DVD", JOptionPane.OK_CANCEL_OPTION);
			if (result == JOptionPane.OK_OPTION) {
				String title = titleField.getText();
				if (title == null || title.isEmpty()) {
					JOptionPane.showMessageDialog(null, title + "not found.");
					return;
				}
				this.dvdlist.removeDVD(titleField.getText());
			}
		} else {
			int selectedIndex = this.dvdJList.getSelectedIndex();
			String title = this.dvdTitles[selectedIndex];
			if (title == null || title.isEmpty()) {
				JOptionPane.showMessageDialog(null, title + "not found.");
				return;
			}
			this.dvdlist.removeDVD(title);
		}
	}
	
	// Open new panel to get user input for which DVD rating user wants as a collection
	private void doGetDVDsByRating() {
		// Request the rating
		String rating = JOptionPane.showInputDialog("Enter rating (G, PG, PG-13, R)");
		if (rating == null) {
			return;		// dialog was cancelled
		}
		rating = rating.toUpperCase();
		
		String results = dvdlist.getDVDsByRating(rating);
		JOptionPane.showMessageDialog(null, "DVDs rated " + rating + ":\n" + results, "DVD by Rating", JOptionPane.INFORMATION_MESSAGE);
	
	}
	
	// Return total running time for entire DVD collection
	private void doGetTotalRunningTime() {
		int total = dvdlist.getTotalRunningTime();
		JOptionPane.showMessageDialog(null, "Total Run Time: " + total + " mins", "Runtime", JOptionPane.PLAIN_MESSAGE);
	        }
	
	// Save and exit panel
	private void doSave() {		
		dvdlist.save();
	}		
}
*/
