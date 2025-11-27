package project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class QueueFrame extends JFrame{
	private ServiceQueue serviceQueue = new ServiceQueue();

    // 2. Define the Swing components
    private JTextField nameField;
    private JButton addButton;
    private JButton serveButton;
    private JTextArea queueDisplayArea;
    private JLabel statusLabel;
    public QueueFrame() {
        // --- Basic Window Setup ---
        setTitle("Customer Service Queue");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout()); // Keep layout simple

        // --- Initialize Components ---
        nameField = new JTextField(15);
        addButton = new JButton("Add Customer");
        serveButton = new JButton("Serve Next Customer");
        statusLabel = new JLabel("Welcome! Add a customer to the line.");
        
        // Use a JScrollPane for the text area
        queueDisplayArea = new JTextArea(10, 30);
        queueDisplayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(queueDisplayArea);
        add(new JLabel("Customer Name:"));
        add(nameField);
        add(addButton);
        add(serveButton);
        add(statusLabel);
        add(scrollPane);
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                if (!name.isEmpty()) {
                    // Call the backend method
                    serviceQueue.addCustomer(name);
                    
                    // Update the GUI
                    statusLabel.setText(name + " was added to the line.");
                    queueDisplayArea.setText(serviceQueue.getQueueStatus());
                    nameField.setText(""); // Clear the input field
                }
            }
        });
        serveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Call the backend method
                String servedCustomer = serviceQueue.serveNextCustomer();
                
                // Update the GUI
                if (servedCustomer != null) {
                    statusLabel.setText("Now serving: " + servedCustomer);
                } else {
                    statusLabel.setText("No one is in line!");
                }
                queueDisplayArea.setText(serviceQueue.getQueueStatus());
            }
        });
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new QueueFrame().setVisible(true);
            }
        });
    }

	}

