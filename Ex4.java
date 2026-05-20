package Lab7;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Ex4 {

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(500, 700);
        frame.setLayout(null);
        frame.setBackground(new Color(220, 220, 220));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel header = new JLabel("Setting");
        header.setBounds(20, 20, 200, 30);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(header);

        String[] items = {"1. General", "2. Wi-Fi", "3. Bluetooth",
                          "4. Mobile Data", "5. Hotsopt", "6. Notification", "Quit"};
        int y = 60;
        for (String item : items) {
            JPanel row = createRow(item);
            row.setBounds(40, y, 400, 50);
            row.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    switch (item) {
                        case "1. General":      openGeneralDialog(frame); break;
                        case "2. Wi-Fi":        openWifiDialog(frame); break;
                        case "3. Bluetooth":    openBluetoothDialog(frame); break;
                        case "4. Mobile Data":  openMobileDataDialog(frame); break;
                        case "5. Hotsopt":      openHotsoptDialog(frame); break;
                        case "6. Notification": openNotificationDialog(frame); break;
                        case "Quit":            System.exit(0); break;
                    }
                }
            });
            frame.add(row);
            y += 60;
        }

        frame.setVisible(true);
    }

    // ── Screen 2: General ────────────────────────────────────────────────────
    static void openGeneralDialog(JFrame parent) {
        JDialog dialog = createDialog(parent, "Setting > General");

        String[] items = {"1. About", "2. Software update", "3. Storage", "Back"};
        int y = 60;
        for (String item : items) {
            JPanel row = createRow(item);
            row.setBounds(40, y, 400, 50);
            row.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    switch (item) {
                        case "1. About":           openAboutDialog(dialog); break;
                        case "2. Software update": openSoftwareUpdateDialog(dialog); break;
                        case "3. Storage":         openStorageDialog(dialog); break;
                        case "Back":               dialog.dispose(); break;
                    }
                }
            });
            dialog.add(row);
            y += 60;
        }

        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 3: About ──────────────────────────────────────────────────────
    static void openAboutDialog(JDialog parent) {
        JDialog dialog = createDialog(parent, "Setting > General > About");

        String[][] info = {{"Name", "Oneplus 15"}, {"Model", "Android"}, {"Version", "16.0"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 3: Software Update ────────────────────────────────────────────
    static void openSoftwareUpdateDialog(JDialog parent) {
        JDialog dialog = createDialog(parent, "Setting > General > Software Update");

        String[][] info = {{"Current Version", "16.0"}, {"Latest Version", "16.1"}, {"Status", "Up to date"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 3: Storage ────────────────────────────────────────────────────
    static void openStorageDialog(JDialog parent) {
        JDialog dialog = createDialog(parent, "Setting > General > Storage");

        String[][] info = {{"Total", "256 GB"}, {"Used", "128 GB"}, {"Free", "128 GB"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 2: Wi-Fi ──────────────────────────────────────────────────────
    static void openWifiDialog(JFrame parent) {
        JDialog dialog = createDialog(parent, "Setting > Wi-Fi");

        String[][] info = {{"Status", "Connected"}, {"Network", "HomeWifi_5G"}, {"Signal", "Strong"}, {"IP Address", "192.168.1.10"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 2: Bluetooth ──────────────────────────────────────────────────
    static void openBluetoothDialog(JFrame parent) {
        JDialog dialog = createDialog(parent, "Setting > Bluetooth");

        String[][] info = {{"Status", "On"}, {"Device", "AirPods Pro"}, {"Connected", "Yes"}, {"Battery", "85%"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 2: Mobile Data ────────────────────────────────────────────────
    static void openMobileDataDialog(JFrame parent) {
        JDialog dialog = createDialog(parent, "Setting > Mobile Data");

        String[][] info = {{"Status", "On"}, {"Carrier", "Cellcard"}, {"Data Used", "3.5 GB"}, {"Remaining", "6.5 GB"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 2: Hotsopt ───────────────────────────────────────────────────
    static void openHotsoptDialog(JFrame parent) {
        JDialog dialog = createDialog(parent, "Setting > Hotsopt");

        String[][] info = {{"Status", "Off"}, {"Name", "Oneplus_15"}, {"Password", "12345678"}, {"Connected", "0 Devices"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Screen 2: Notification ───────────────────────────────────────────────
    static void openNotificationDialog(JFrame parent) {
        JDialog dialog = createDialog(parent, "Setting > Notification");

        String[][] info = {{"Allow Notifications", "On"}, {"Show Previews", "Always"}, {"Sound", "On"}, {"Vibration", "On"}};
        int y = 70;
        for (String[] row : info) {
            dialog.add(createInfoRow(row[0], row[1], y));
            y += 45;
        }

        addBackButton(dialog, y + 20, e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    // Creates a base dialog with header label
    static JDialog createDialog(Window parent, String title) {
        JDialog dialog = new JDialog((Window) parent, title, Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(500, 700);
        dialog.setLayout(null);
        dialog.getContentPane().setBackground(new Color(220, 220, 220));

        JLabel header = new JLabel(title);
        header.setBounds(20, 20, 460, 30);
        header.setFont(new Font("Arial", Font.BOLD, 18));
        dialog.add(header);

        return dialog;
    }

    // Creates a key-value info row (left label + right label)
    static JPanel createInfoRow(String key, String value, int y) {
        JPanel panel = new JPanel(null);
        panel.setBounds(40, y, 400, 30);
        panel.setBackground(new Color(220, 220, 220));

        JLabel keyLabel = new JLabel(key);
        keyLabel.setBounds(10, 0, 200, 30);
        keyLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel valLabel = new JLabel(value);
        valLabel.setBounds(280, 0, 120, 30);
        valLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(keyLabel);
        panel.add(valLabel);
        return panel;
    }

    // Adds a Back button row to a dialog
    static void addBackButton(JDialog dialog, int y, ActionListener action) {
        JPanel backRow = createRow("Back");
        backRow.setBounds(40, y, 400, 50);
        backRow.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                action.actionPerformed(null);
            }
        });
        dialog.add(backRow);
    }

    // Creates a clickable white row panel
    static JPanel createRow(String text) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.white);
        p.setBorder(BorderFactory.createLineBorder(Color.lightGray));
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        p.add(label, BorderLayout.WEST);
        return p;
    }
}