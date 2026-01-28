package FA_App.FA_DesktopApp.CustomControl;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;

import FA_Infraestructure.FA_AppStyle;

public class FA_TextBox extends JTextField {

    public FA_TextBox() {
        customizeComponent();
    }

    private void customizeComponent() {
        setBorderRect();
        setBorderDownLine();
        setFont(FA_AppStyle.FONT);  
        setForeground(FA_AppStyle.COLOR_FONT_LIGHT);  
        setCaretColor(FA_AppStyle.COLOR_CURSOR);   // Color del cursor
        setMargin(new Insets(4, 4, 4, 4));      // Ajusta los márgenes
        setOpaque(false);                       // Fondo transparente
        //setUI(new BasicTextFieldUI());        // Para deshabilitar el subrayado por defecto
    }

    public void setBorderRect() {
        Border lineBorder = BorderFactory.createLineBorder(FA_AppStyle.COLOR_BORDER);
        Border emptyBorder = new EmptyBorder(4, 4, 4, 4);  // Márgenes internos
        setBorder( new CompoundBorder(lineBorder, emptyBorder));
    }

    private void setBorderDownLine(){
        int thickness = 1;
        setBorder(  BorderFactory.createCompoundBorder(
                    BorderFactory.createEmptyBorder(0, 0, thickness, 0),
                    BorderFactory.createMatteBorder(0, 0, thickness, 0, FA_AppStyle.COLOR_BORDER) 
        ));
    }
}
