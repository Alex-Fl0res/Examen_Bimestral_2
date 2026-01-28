//  © 2K26 ❱──💀──❰ pat_mic ? code is life : life is code
package FA_Infraestructure;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Properties;

import FA_Infraestructure.FA_Tools.FA_CMD;

public abstract class FA_AppConfig {
    private static final Properties props = new Properties();
   
    private static final String APP_PROPERTIES      = "app.properties";
    private static final String KEY_DB_NAME         = "db.File"     ;
    private static final String KEY_FILE_LOG        = "df.logFile"  ;
    private static final String KEY_RES_IMG_MAIN    = "res.img.Main";
    private static final String KEY_RES_IMG_LOGO    = "res.img.Logo";
    private static final String KEY_RES_IMG_SPLASH  = "res.img.Splash";
    
    // Configuración dinámica  (Sin recompilar)
    public static final String getDATABASE  (){ return getProperty( KEY_DB_NAME      ); }
    public static final String getLOGFILE   (){ return getProperty( KEY_FILE_LOG     ); }
    
    // Resources .  Recurso estático empaquetado
    public static final URL getImgMain      (){ return getAppResource( KEY_RES_IMG_MAIN   ); }
    public static final URL getImgLogo      (){ return getAppResource( KEY_RES_IMG_LOGO   ); }
    public static final URL getImgSplash    (){ return getAppResource( KEY_RES_IMG_SPLASH ); }
    
    // AppMSGs
    public static final String MSG_DEFAULT_ERROR    = "Ups! Error inesperado. Por favor, contacte al administrador del sistema.";
    public static final String MSG_DEFAULT_CLASS    = "undefined";
    public static final String MSG_DEFAULT_METHOD   = "undefined";

    static {
        try (InputStream appProperties = new FileInputStream(APP_PROPERTIES)) {
            props.load(appProperties);
        } catch (IOException e) {
            FA_CMD.printlnError("ERROR al cargar ❱❱ " + e.getMessage());
        }
    }

    private FA_AppConfig(){}

    static String getProperty(String key) {
        String path = props.getProperty(key);
        FA_CMD.println("AppConfig ❱❱ "+ APP_PROPERTIES +"." + key + " : "+ path);
        if(path != null)
            return  path;
        else
            FA_CMD.printlnError("ERROR ❱❱ " + APP_PROPERTIES +"." + key + " : "+ path);
        return null;
    }

    static URL getAppResource(String key) {
        String path = getProperty(key);
    if (path != null) {
        // Limpiamos la ruta por si tiene espacios o barras invertidas
        path = path.trim().replace("\\", "/");
        
        // Si la ruta en el properties empieza con "Infrastructure", 
        // y como estamos dentro de src, necesitamos que sea relativa al classpath
        if (!path.startsWith("/")) {
            path = "/" + path;
        }

        URL res = FA_AppConfig.class.getResource(path);
        if (res == null) {
            // Intento desesperado: buscarlo sin el / inicial
            res = FA_AppConfig.class.getResource(path.substring(1));
        }
        
        if (res == null) {
            System.err.println("AppConfig ❱❱ No se encontró el recurso en: " + path);
        }
        return res;
    }
    return null;
    }
    //orden 3526516 0999508900
}