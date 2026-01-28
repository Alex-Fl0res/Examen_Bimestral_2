package FA_App.FA_DesktopApp.CustomControl;

import javax.swing.ImageIcon;

import FA_Infraestructure.FA_AppStyle;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
    
public class FA_LabelLink extends FA_Label implements MouseListener {

    FA_LabelLink(String text){
        super(text);
        setPersonalizacion();
    }

    FA_LabelLink(String text, String iconPath){
        super(text);
        setPersonalizacion();
        setIcon(new ImageIcon(iconPath));
    }
    
    void setPersonalizacion(){
        addMouseListener(this);
        setOpaque(false);
        setForeground(FA_AppStyle.COLOR_FONT);
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        // code
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // code
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // code
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        this.setCursor(FA_AppStyle.CURSOR_HAND);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        this.setCursor(FA_AppStyle.CURSOR_DEFAULT);
    }
}
