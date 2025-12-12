import java.awt.*;
import java.io.*;
import java.net.Socket;
import javax.swing.*;

public class ChatClientGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public ChatClientGUI() {
        setTitle("Chat Client");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat area (non-editable)
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(chatArea);
        add(scroll, BorderLayout.CENTER);

        // Panel for input and button
        JPanel bottomPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Send");

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // Connect to server
        connectToServer();

        // Send button action
        sendButton.addActionListener(e -> sendMessage());

        // Press ENTER to send message
        inputField.addActionListener(e -> sendMessage());

        setVisible(true);

        // Start thread to read server messages
        new Thread(this::receiveMessages).start();
    }

    private void connectToServer() {
        try {
            String host = "localhost";
            int port = 5000;

            socket = new Socket(host, port);
            chatArea.append("Connected to server!\n");

            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

        } catch (Exception e) {
            chatArea.append("Error connecting to server!\n");
        }
    }

    private void sendMessage() {
        String msg = inputField.getText().trim();

        if (!msg.isEmpty()) {
            out.println(msg);
            chatArea.append("You: " + msg + "\n");
            inputField.setText("");

            if (msg.equalsIgnoreCase("exit")) {
                try {
                    socket.close();
                } catch (Exception ignored) {}
                System.exit(0);
            }
        }
    }

    private void receiveMessages() {
        try {
            String msg;
            while ((msg = in.readLine()) != null) {
                chatArea.append("Server: " + msg + "\n");
            }
        } catch (Exception e) {
            chatArea.append("Disconnected from server.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatClientGUI::new);
    }
}