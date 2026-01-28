package FA_App.FA_DesktopApp.Forms;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import FA_App.FA_DesktopApp.CustomControl.FA_Button;
import FA_Infraestructure.FA_AppConfig;



public class FA_AppMenu extends JPanel {
    private final List<FA_Button> menuItems = new ArrayList<>();
    private final JPanel buttonsPanel = new JPanel();

    public FA_AppMenu() {
        initComponents();
    }

    private void initComponents() {
        setBackground(new Color(191, 255, 0));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(250, getHeight()));

        // add-logo
        try {
            Image logo = ImageIO.read(FA_AppConfig.getImgLogo());
            logo = logo.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            add(new JLabel(new ImageIcon(logo)));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // panel para los items del menu
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        add(buttonsPanel);

        // glue para empujar el copyright
        add(Box.createVerticalGlue());
        add(new JLabel(" ──❰ 💀 ❱── © 2K26 STRELITZIA "));
    }

    public void addMenuItem(FA_Button button) {
        menuItems.add(button);
        buttonsPanel.add(button);
        buttonsPanel.revalidate();
        buttonsPanel.repaint();
    }

    public List<FA_Button> getMenuItems() {
        return menuItems;
    }
}
