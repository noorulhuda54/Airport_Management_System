package airportmanagementsystem;

import javax.swing.SwingUtilities;

public class AirportManagementSystem {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainMenu();
            }
        });
    }
}
