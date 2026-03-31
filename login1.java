import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class login1 extends JFrame{
    private JPanel panel1;
    private JButton logInSignUpButton;
    private JButton scheduleButton;
    private JButton listButton;
    private JTextField textField1;
    private JTextField textField2;
    private JPanel sidebar;
    private JButton submitButton;
    private JButton registrationButton;

    login1() {
        setTitle("School Bus Tracking System");
        setContentPane(panel1);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(500, 500);
        setVisible(true);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String inputID = textField1.getText();    // updated
                String inputName = textField2.getText();  // updated

                if (inputID.isEmpty() || inputName.isEmpty()) {
                    JOptionPane.showMessageDialog(panel1, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                } else if (inputID.equals("2024-0001") && inputName.equalsIgnoreCase("Admin")) {
                    JOptionPane.showMessageDialog(panel1, "Login Successful! Welcome, " + inputName);
                } else {
                    JOptionPane.showMessageDialog(panel1, "Invalid Student ID or Name", "Login Failed", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        logInSignUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        registrationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        scheduleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        listButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }

    public static void main(String[] args) { // added String[] args
        new login1();
    }
}