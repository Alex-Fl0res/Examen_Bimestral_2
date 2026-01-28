package FA_Infraestructure.FA_Tools;

public abstract class FA_CMD {

    private FA_CMD() {}

    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void println(String msg){
        System.out.println(FA_CMDColor.CYAN + msg + FA_CMDColor.RESET);
    } 
    public static void printlnError(String msg){
        System.out.println(FA_CMDColor.RED + msg + FA_CMDColor.RESET);
    } 
}
