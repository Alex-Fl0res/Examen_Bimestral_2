package FA_App.FA_DesktopApp.CustomControl;

import javax.swing.*;

import FA_Infraestructure.FA_AppStyle;

import java.awt.*;

public class FA_LabelText extends JPanel{
    private FA_Label    lblEtiqueta = new FA_Label();
    private FA_TextBox  txtContenido= new FA_TextBox();

    public FA_LabelText(String etiqueta) {
        setLayout(new BorderLayout());

        lblEtiqueta.setCustomizeComponent(  etiqueta, 
                                            FA_AppStyle.FONT_SMALL, 
                                            FA_AppStyle.COLOR_FONT_LIGHT, 
                                            FA_AppStyle.ALIGNMENT_LEFT); 
        add(lblEtiqueta, BorderLayout.NORTH);
        add(txtContenido, BorderLayout.CENTER);
    }
    
    public String getText() {
        return txtContenido.getText();
    }
}
