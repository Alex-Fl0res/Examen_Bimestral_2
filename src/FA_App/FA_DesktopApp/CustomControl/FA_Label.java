package FA_App.FA_DesktopApp.CustomControl;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;

import FA_Infraestructure.FA_AppStyle;

public class FA_Label extends JLabel{
    public FA_Label(){
        customizeComponent();
    }
    public FA_Label(String text){
        setText(text);
        customizeComponent();
    }
    private void customizeComponent(){
        setCustomizeComponent(getText(), FA_AppStyle.FONT, FA_AppStyle.COLOR_FONT_LIGHT, FA_AppStyle.ALIGNMENT_LEFT);
    }
    public void setCustomizeComponent(String text, Font  font, Color color_font, int alignment) {
        setText(text);
        setFont(font);
        setOpaque(false);
        setBackground(null);
        setForeground(color_font);
        setHorizontalAlignment(alignment);
        //setIcon(new ImageIcon(iconPath));
    }
}