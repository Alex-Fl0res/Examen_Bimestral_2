package FA_App.FA_DesktopApp.Forms;

import java.awt.BorderLayout;
import java.awt.Container;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import FA_App.FA_DesktopApp.CustomControl.FA_Button;
import FA_Infraestructure.FA_AppMSG;


public class FA_AppStart extends JFrame {
    FA_AppMenu   pnlMenu = new FA_AppMenu();
    JPanel    pnlMain = new FA_PHome();

    public FA_AppStart(String tilteApp) {
        initComponents(tilteApp);

        FA_Button btnHome   = new FA_Button("🐜 Home");
        FA_Button btnSexo   = new FA_Button("🐜 Sexo");
        FA_Button btnEtnia   = new FA_Button("🐜 Etnia");
        FA_Button btnEstadoCivil   = new FA_Button("🐜 Estado Civil");
        FA_Button btnTipoPersona   = new FA_Button("🐜 Tipo Persona");
        FA_Button btnIABot   = new FA_Button("🐜 IA Bot");
        FA_Button btnPersona = new FA_Button("🐜 Persona");
        FA_Button btnExaBot = new FA_Button("🐜 ExaBot");


        btnHome   .addActionListener(e -> setPanel(new FA_PHome()));
        btnSexo   .addActionListener(e -> setPanel(new FA_PSexo()));
        btnEtnia   .addActionListener(e -> setPanel(new FA_PEtnia()));
        btnEstadoCivil   .addActionListener(e -> setPanel(new FA_PEstadoCivil()));
        btnTipoPersona   .addActionListener(e -> setPanel(new FA_PTipoPersona()));
        btnIABot .addActionListener(e -> setPanel(new FA_PIABot()));
        btnPersona.addActionListener(e -> setPanel(new FA_PPersona()));
        btnExaBot.addActionListener(e -> setPanel(new FA_PExaBot()));

        pnlMenu.addMenuItem(btnHome   );
        pnlMenu.addMenuItem(btnSexo   );
        pnlMenu.addMenuItem(btnEtnia   );
        pnlMenu.addMenuItem(btnEstadoCivil   );
        pnlMenu.addMenuItem(btnTipoPersona   );
        pnlMenu.addMenuItem(btnIABot );
        pnlMenu.addMenuItem(btnPersona);
        pnlMenu.addMenuItem(btnExaBot);

    }

    private void setPanel(JPanel formularioPanel) {
        Container container = getContentPane();
        container.remove(pnlMain);
        pnlMain = formularioPanel;
        container.add(pnlMain, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private void initComponents(String tilteApp) {
        setTitle(tilteApp);
        setSize(930, 600);
        setResizable(false);
        setLocationRelativeTo(null); // Centrar en la pantalla
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Crear un contenedor para los dos paneles usando BorderLayout
        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        // Agregar los paneles al contenedor
        container.add(pnlMenu, BorderLayout.WEST);
        container.add(pnlMain, BorderLayout.CENTER);
        setVisible(true);
    }
}