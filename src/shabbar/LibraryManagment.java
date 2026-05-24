package shabbar;



import java.awt.Color;
import java.awt.EventQueue;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class LibraryManagment extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;

	JRadioButton rdbtnNewRadioButton;
	JRadioButton rdbtnNewRadioButton_1;
	JComboBox<String> comboBox;
	JTextArea textArea;

	ButtonGroup bg = new ButtonGroup();

	
	class EmptyFieldException extends Exception {
		public EmptyFieldException(String message) {
			super(message);
		}
	}

	class InvalidRollNumberException extends Exception {
		public InvalidRollNumberException(String message) {
			super(message);
		}
	}

	class InvalidDateException extends Exception {
		public InvalidDateException(String message) {
			super(message);
		}
	}

	class NullSelectionException extends Exception {
		public NullSelectionException(String message) {
			super(message);
		}
	}

	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {

			public void run() {

				try {

					LibraryManagment frame = new LibraryManagment();
					frame.setVisible(true);

				} catch (Exception e) {

					e.printStackTrace();
				}
			}
		});
	}

	public LibraryManagment() {

		setTitle("Library Management System");

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 720, 500);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(230, 240, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		

		JLabel lblNewLabel = new JLabel("Library Management System");
		lblNewLabel.setForeground(new Color(0, 0, 128));
		lblNewLabel.setBounds(250, 20, 250, 25);
		contentPane.add(lblNewLabel);

		

		JLabel lblNewLabel_1 = new JLabel("Student Name");
		lblNewLabel_1.setForeground(new Color(102, 0, 102));
		lblNewLabel_1.setBounds(40, 70, 100, 20);
		contentPane.add(lblNewLabel_1);

		textField = new JTextField();
		textField.setBounds(180, 70, 180, 25);
		textField.setBackground(new Color(255, 255, 204));
		contentPane.add(textField);

		

		JLabel lblNewLabel_2 = new JLabel("Roll Number");
		lblNewLabel_2.setForeground(new Color(102, 0, 102));
		lblNewLabel_2.setBounds(40, 110, 100, 20);
		contentPane.add(lblNewLabel_2);

		textField_1 = new JTextField();
		textField_1.setBounds(180, 110, 180, 25);
		textField_1.setBackground(new Color(255, 255, 204));
		contentPane.add(textField_1);

		

		JLabel lblNewLabel_3 = new JLabel("Book Title");
		lblNewLabel_3.setForeground(new Color(102, 0, 102));
		lblNewLabel_3.setBounds(40, 150, 100, 20);
		contentPane.add(lblNewLabel_3);

		textField_2 = new JTextField();
		textField_2.setBounds(180, 150, 180, 25);
		textField_2.setBackground(new Color(255, 255, 204));
		contentPane.add(textField_2);


		JLabel lblNewLabel_4 = new JLabel("Book Type");
		lblNewLabel_4.setForeground(new Color(102, 0, 102));
		lblNewLabel_4.setBounds(40, 190, 100, 20);
		contentPane.add(lblNewLabel_4);

		rdbtnNewRadioButton = new JRadioButton("New Edition");
		rdbtnNewRadioButton.setBounds(180, 190, 120, 25);
		rdbtnNewRadioButton.setBackground(new Color(230, 240, 255));
		contentPane.add(rdbtnNewRadioButton);

		rdbtnNewRadioButton_1 = new JRadioButton("Old Edition");
		rdbtnNewRadioButton_1.setBounds(310, 190, 120, 25);
		rdbtnNewRadioButton_1.setBackground(new Color(230, 240, 255));
		contentPane.add(rdbtnNewRadioButton_1);

		bg.add(rdbtnNewRadioButton);
		bg.add(rdbtnNewRadioButton_1);

		

		JLabel lblNewLabel_5 = new JLabel("Issue Date");
		lblNewLabel_5.setForeground(new Color(102, 0, 102));
		lblNewLabel_5.setBounds(40, 230, 100, 20);
		contentPane.add(lblNewLabel_5);

		textField_3 = new JTextField();
		textField_3.setBounds(180, 230, 180, 25);
		textField_3.setBackground(new Color(255, 255, 204));
		contentPane.add(textField_3);

		

		JLabel lblNewLabel_6 = new JLabel("Return Date");
		lblNewLabel_6.setForeground(new Color(102, 0, 102));
		lblNewLabel_6.setBounds(40, 270, 100, 20);
		contentPane.add(lblNewLabel_6);

		textField_4 = new JTextField();
		textField_4.setBounds(180, 270, 180, 25);
		textField_4.setBackground(new Color(255, 255, 204));
		contentPane.add(textField_4);

	

		JLabel lblNewLabel_7 = new JLabel("Book Category");
		lblNewLabel_7.setForeground(new Color(102, 0, 102));
		lblNewLabel_7.setBounds(40, 310, 120, 20);
		contentPane.add(lblNewLabel_7);

		comboBox = new JComboBox<>();

		comboBox.addItem("Select Category");
		comboBox.addItem("Programming");
		comboBox.addItem("Database");
		comboBox.addItem("Networking");
		comboBox.addItem("AI");

		comboBox.setBounds(180, 310, 180, 25);
		comboBox.setBackground(new Color(204, 255, 255));

		contentPane.add(comboBox);

		

		JLabel lblNewLabel_8 = new JLabel("Remarks");
		lblNewLabel_8.setForeground(new Color(102, 0, 102));
		lblNewLabel_8.setBounds(40, 350, 100, 20);
		contentPane.add(lblNewLabel_8);

		textArea = new JTextArea();
		textArea.setBounds(180, 350, 180, 60);
		textArea.setBackground(new Color(255, 228, 225));

		contentPane.add(textArea);

		

		JButton btnNewButton = new JButton("Issue Book");
		btnNewButton.setBounds(180, 425, 130, 30);

		btnNewButton.setBackground(new Color(0, 153, 76));
		btnNewButton.setForeground(Color.BLACK);

		contentPane.add(btnNewButton);

	
		JButton btnNewButton_1 = new JButton("Reset");
		btnNewButton_1.setBounds(340, 425, 130, 30);

		btnNewButton_1.setBackground(new Color(255, 204, 0));
		btnNewButton_1.setForeground(Color.BLACK);

		contentPane.add(btnNewButton_1);

		

		JButton btnNewButton_2 = new JButton("Exit");
		btnNewButton_2.setBounds(500, 425, 130, 30);

		btnNewButton_2.setBackground(new Color(204, 0, 0));
		btnNewButton_2.setForeground(Color.BLACK);

		contentPane.add(btnNewButton_2);

		
		btnNewButton.addActionListener(e -> {

			try {

				validateData();

				JOptionPane.showMessageDialog(null,
						"Book Issued Successfully!");

			}

			catch (EmptyFieldException ex) {

				JOptionPane.showMessageDialog(null,
						ex.getMessage());
			}

			catch (InvalidRollNumberException ex) {

				JOptionPane.showMessageDialog(null,
						ex.getMessage());
			}

			catch (InvalidDateException ex) {

				JOptionPane.showMessageDialog(null,
						ex.getMessage());
			}

			catch (NullSelectionException ex) {

				JOptionPane.showMessageDialog(null,
						ex.getMessage());
			}

			catch (NumberFormatException ex) {

				JOptionPane.showMessageDialog(null,
						"Roll Number must be numeric!");
			}

			catch (Exception ex) {

				JOptionPane.showMessageDialog(null,
						"Unexpected Error: "
								+ ex.getMessage());
			}

			finally {

				JOptionPane.showMessageDialog(null,
						"Operation Completed");
			}

		});



		btnNewButton_1.addActionListener(e -> {

			textField.setText("");
			textField_1.setText("");
			textField_2.setText("");
			textField_3.setText("");
			textField_4.setText("");

			textArea.setText("");

			bg.clearSelection();

			comboBox.setSelectedIndex(0);

			
			textField.setBackground(Color.WHITE);
			textField_1.setBackground(Color.WHITE);
			textField_2.setBackground(Color.WHITE);
			textField_3.setBackground(Color.WHITE);
			textField_4.setBackground(Color.WHITE);

		});

		

		btnNewButton_2.addActionListener(e -> {

			System.exit(0);

		});

	}

	

	public void validateData() throws Exception {

		String name = textField.getText();
		String roll = textField_1.getText();
		String book = textField_2.getText();
		String issueDate = textField_3.getText();
		String returnDate = textField_4.getText();

		

		textField.setBackground(Color.WHITE);
		textField_1.setBackground(Color.WHITE);
		textField_2.setBackground(Color.WHITE);
		textField_3.setBackground(Color.WHITE);
		textField_4.setBackground(Color.WHITE);

		

		if (name.isEmpty()) {

			textField.setBackground(Color.PINK);
		}

		if (roll.isEmpty()) {

			textField_1.setBackground(Color.PINK);
		}

		if (book.isEmpty()) {

			textField_2.setBackground(Color.PINK);
		}

		if (issueDate.isEmpty()) {

			textField_3.setBackground(Color.PINK);
		}

		if (returnDate.isEmpty()) {

			textField_4.setBackground(Color.PINK);
		}

		if (name.isEmpty() || roll.isEmpty()
				|| book.isEmpty()
				|| issueDate.isEmpty()
				|| returnDate.isEmpty()) {

			throw new EmptyFieldException(
					"All Fields Are Required!");
		}

	

		Integer.parseInt(roll);

	

		if (!roll.matches("[0-9]+")) {

			throw new InvalidRollNumberException(
					"Invalid Roll Number!");
		}


		if (!rdbtnNewRadioButton.isSelected()
				&& !rdbtnNewRadioButton_1.isSelected()) {

			throw new NullSelectionException(
					"Please Select Book Type!");
		}

		

		if (comboBox.getSelectedIndex() == 0) {

			throw new NullSelectionException(
					"Please Select Book Category!");
		}

	
		

		SimpleDateFormat sdf =
				new SimpleDateFormat("dd/MM/yyyy");

		Date issue = sdf.parse(issueDate);

		Date ret = sdf.parse(returnDate);

		if (ret.before(issue)) {

			throw new InvalidDateException(
					"Return Date cannot be earlier than Issue Date!");
		}

	}

}