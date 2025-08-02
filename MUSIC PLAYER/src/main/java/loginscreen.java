import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.InputStream;
import java.awt.Image;
import java.awt.Dimension;

public class loginscreen extends JFrame implements ActionListener {
 
    Container container = getContentPane();
    JLabel userLabel = new JLabel("Username:");
    JLabel passwordLabel = new JLabel("Password:");
    JTextField userTextField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton loginButton = new JButton("LOGIN");
    JButton resetButton = new JButton("RESET");
    JCheckBox showPassword = new JCheckBox("Show Password");
    JButton registerButton = new JButton("REGISTER");
    JLabel applogo = new JLabel(new ImageIcon("/ICONS/RhythmBox.png"));
    
 
    UserPersist UsrPers = new UserPersist();
    
    loginscreen() {
    	setColors();
        setLayoutManager();
        setLocationAndSize();
        addComponentsToContainer();
        addActionEvent();
 
    }
    
    
    public void setColors() {
    	
    	container.setBackground(Color.DARK_GRAY);
    	showPassword.setBackground(Color.DARK_GRAY);
    	showPassword.setForeground(Color.WHITE);
    	
        userLabel.setForeground(Color.WHITE);
        passwordLabel.setForeground(Color.WHITE);
        
        userTextField.setBackground(Color.WHITE);
        passwordField.setBackground(Color.WHITE);
        
        userTextField.setForeground(Color.DARK_GRAY);
        passwordField.setForeground(Color.DARK_GRAY);
    	
        loginButton.setBackground(Color.ORANGE);
        resetButton.setBackground(Color.RED);
        registerButton.setBackground(Color.ORANGE);
        loginButton.setForeground(Color.WHITE);
        resetButton.setForeground(Color.WHITE);
        registerButton.setForeground(Color.WHITE);
        
        
        loginButton.setBorder(BorderFactory.createLineBorder(Color.ORANGE));
        resetButton.setBorder(BorderFactory.createLineBorder(Color.RED));
        registerButton.setBorder(BorderFactory.createLineBorder(Color.ORANGE));
    }
 
    public void setLayoutManager() {
        container.setLayout(null);
    }
 
    public void setLocationAndSize() {
    	applogo.setBounds(20, 120, 50, 30);
        userLabel.setBounds(50, 120, 100, 30);
        userTextField.setBounds(50, 160, 250, 30);
        passwordLabel.setBounds(50, 210, 100, 30);
        passwordField.setBounds(50, 250, 250, 30);
        showPassword.setBounds(185, 285, 150, 30);
        loginButton.setBounds(50, 330, 100, 30);
        resetButton.setBounds(200, 330, 100, 30);
        registerButton.setBounds(50, 380, 250, 30);

    }
 
    public void addComponentsToContainer() {
    	container.add(applogo);
        container.add(userLabel);
        container.add(passwordLabel);
        container.add(userTextField);
        container.add(passwordField);
        container.add(showPassword);
        container.add(loginButton);
        container.add(resetButton);
        container.add(registerButton);
    }
 
    public void addActionEvent() {
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);
        showPassword.addActionListener(this);
        registerButton.addActionListener(this);
    }
 
 
    @Override
    public void actionPerformed(ActionEvent e) {
        //Coding Part of LOGIN button
        if (e.getSource() == loginButton) {
            String userText;
            String pwdText;
            userText = userTextField.getText();
            pwdText = passwordField.getText();
            
            UserEntity user = UsrPers.getUserByUsernameAndPassword(userText, pwdText);
            
            if (user != null) {
            	
            	
            	
                JOptionPane.showMessageDialog(this, "Login Successful" + " " + user.getUsername());
                
                
                
                Application a = new Application(user.getUsername());
                
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }
 
        }
        //Coding Part of RESET button
        if (e.getSource() == resetButton) {
            userTextField.setText("");
            passwordField.setText("");
        }
       //Coding Part of showPassword JCheckBox
        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('*');
            }
 
 
        }
        
        //Coding Part of RESET button
        if (e.getSource() == this.registerButton) {
            Registration r = new Registration();
        }
    }
 

}
class Login {
    public static void main(String[] a) {
    	loginscreen frame = new loginscreen();
        frame.setTitle("Login Form");
        frame.setVisible(true);
        frame.setBounds(10, 10, 370, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        
    }
}