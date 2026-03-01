
package config;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import mysystem.login;
import javax.swing.SwingUtilities;

/**
 *
 * @author K
 */
public class AuthGuard {
    
    public static void protect(JFrame frame){

        if(!UserSession.isLoggedIn){

            JOptionPane.showMessageDialog(
                frame,
                "You must log in first!",
                "Access Denied",
                JOptionPane.WARNING_MESSAGE
            );

            frame.dispose();

            SwingUtilities.invokeLater(() -> {
                new login().setVisible(true);
            });
        }
    }
    
}
