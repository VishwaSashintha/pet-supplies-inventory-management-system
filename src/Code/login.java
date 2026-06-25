package Code;

import Interface.Adminmenu;
import Interface.Cashiermenu;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JOptionPane;
import Interface.Login;

public class login {

    public void logindetails(String user, String pass) {
        
        String username1 = null, password1 = null;

        try {
            File CashierLog = new File("C:\\Users\\Pasan\\Documents\\NetBeansProjects\\JavaApplication1\\txt\\newCashierLogin.txt");
            Scanner log = new Scanner(CashierLog);
            
            if (log.hasNextLine()) {
                username1 = log.nextLine();
            }
            if (log.hasNextLine()) {
                password1 = log.nextLine();
            }
            log.close();
            
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: Cashier login file not found.");
            return;
        }

        if (user.equals("admin") && pass.equals("admin123")) {
            Adminmenu adminP = new Adminmenu();
            adminP.setVisible(true);
            disposeCurrentWindow();
            
        } else if (user.equals("cashier") && pass.equals("cashier123")) {
            Cashiermenu cashierP = new Cashiermenu();
            cashierP.setVisible(true);
            disposeCurrentWindow();
            
        } else if (user.equals(username1) && pass.equals(password1)) {
            encapname insertName = new encapname();
            insertName.setName(user);
            JOptionPane.showMessageDialog(null, "Welcome " + insertName.getName());
            
            Cashiermenu cashierP = new Cashiermenu();
            cashierP.setVisible(true);
            disposeCurrentWindow();
            
        } else {
            JOptionPane.showMessageDialog(null, "Incorrect Username or Password!!");
            Login loginP = new Login();
            loginP.setVisible(true);
        }
    }

    private void disposeCurrentWindow() {
        // Add code here to close the login window.
        // If this method is within a JFrame class, you can use `this.dispose();`
    }
}
