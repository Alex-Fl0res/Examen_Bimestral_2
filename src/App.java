import FA_App.FA_DesktopApp.Forms.FA_AppSplashScreen;
import FA_App.FA_DesktopApp.Forms.FA_AppStart;

public class App {
    public static void main(String[] args)   {
        try {
            new FA_AppSplashScreen();
            new FA_AppStart("Ant-Bot System v1.0");
        } catch (Exception e) {
            System.out.println("Error al iniciar la UI: " + e.getMessage());
        }
    }
}