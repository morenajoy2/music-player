import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;

public class Registration {
    private JFrame frame;
    private JPanel pnlMainRegistration;
    private JPanel pnlInputField;
    private JPanel pnlButton;
    private JLabel lblUsername;
    private JLabel lblPassword;
    private JLabel lblPasswordConfirmed;
    private JTextField tfUsername;
    private JTextField tfPassword;
    private JTextField tfPasswordConfirmed;
    private JButton btnAdd;

    private UserPersist userPersist;
    private UserEntity userEntity;

    private JTextArea ta;

    public Registration() {

        userPersist = new UserPersist();
        //userEntity = new UserEntity();

        frame = new JFrame();
        frame.setTitle("Register");

        pnlMainRegistration = new JPanel(new GridBagLayout());
        
        pnlMainRegistration.setBackground(Color.DARK_GRAY);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); 
        gbc.fill = GridBagConstraints.HORIZONTAL; 

        // Inputting Field Panel
        pnlInputField = new JPanel(new GridBagLayout());

        lblUsername = new JLabel("Create Username:");
        tfUsername = new JTextField(10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        pnlInputField.add(lblUsername, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        pnlInputField.add(tfUsername, gbc);

        lblPassword = new JLabel("Set Password:");
        tfPassword = new JTextField(10);

        gbc.gridx = 0;
        gbc.gridy = 1;
        pnlInputField.add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        pnlInputField.add(tfPassword, gbc);

        lblPasswordConfirmed = new JLabel("Confirmed Password:");
        tfPasswordConfirmed = new JTextField(10);

        gbc.gridx = 0;
        gbc.gridy = 2;
        pnlInputField.add(lblPasswordConfirmed, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        pnlInputField.add(tfPasswordConfirmed, gbc);

        pnlMainRegistration.add(pnlInputField, gbc);

        // All Buttons Panel
        pnlButton = new JPanel(new GridBagLayout());

        btnAdd = new JButton("Register User");
        btnAdd.setBackground(Color.ORANGE);
        btnAdd.setForeground(Color.WHITE);
        
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {

                UserEntity userEntity = new UserEntity();

                userEntity.setUsername(tfUsername.getText());
                userEntity.setPassword(tfPassword.getText());
                userEntity.setPasswordConfirmed(tfPassword.getText().equals(tfPasswordConfirmed.getText()));
                userPersist.updateUser(userEntity);
                clear();
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2; // Buttons will span across two columns
        gbc.anchor = GridBagConstraints.CENTER; // Buttons will be centered horizontally
        pnlButton.add(btnAdd, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        pnlMainRegistration.add(pnlButton, gbc);

        frame.add(pnlMainRegistration);

        frame.setVisible(true);
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        lblUsername.setForeground(Color.WHITE);
        lblPassword.setForeground(Color.WHITE);
        lblPasswordConfirmed.setForeground(Color.WHITE);
        
        pnlInputField.setBackground(Color.DARK_GRAY);
        pnlButton.setBackground(Color.DARK_GRAY);

    }

    

    public void refresh() {
        List<UserEntity> list = userPersist.getUsersList();
        ta.setText("");

        for (UserEntity usr : list) {
            ta.append(usr.toString() + "\n");
        }
    }

    public void clear() {
        tfUsername.setText(null);
        tfPassword.setText(null);
        tfPasswordConfirmed.setText(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Registration();
            }
        });
    }
}
