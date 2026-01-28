package FA_App.FA_DesktopApp.Forms;

import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import FA_Infraestructure.FA_AppConfig;
import FA_Infraestructure.FA_AppException;
import FA_Infraestructure.FA_AppMSG;



public class FA_PHome extends JPanel {
    private ImageIcon originalIcon;

    public FA_PHome() {
        originalIcon = new ImageIcon(FA_AppConfig.getImgMain());
        setLayout(new BorderLayout());

        // Escalado dinámico cuando el componente se redimensiona
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateImage();
            }
        });
    }

    private void updateImage() {
        try {
            int width = getWidth();
            int height = getHeight();

            if (width > 0 && height > 0) {
                Image originalImage = originalIcon.getImage();
                Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);

                removeAll(); // Limpiar contenido anterior
                JLabel imageLabel = new JLabel(scaledIcon);
                imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
                imageLabel.setVerticalAlignment(SwingConstants.CENTER);
                add(imageLabel, BorderLayout.CENTER);
                revalidate();
                repaint();
            }
        } catch (Exception e) {
            FA_AppException er = new FA_AppException("Ups..! Error en la imagen de inicio", e, getClass(), "initComponents()");
            FA_AppMSG.showError(er.getMessage());
        }
    }
}
