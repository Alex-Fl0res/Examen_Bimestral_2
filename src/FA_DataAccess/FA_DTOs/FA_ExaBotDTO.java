package FA_DataAccess.FA_DTOs;

public class FA_ExaBotDTO {
    private Integer IdExaBot;
    private Integer IdIABot;
    private Integer IdPersona;
    private String  Nombre;
    private String  Serie;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;

    public FA_ExaBotDTO () {}
    public FA_ExaBotDTO(Integer idExaBot, Integer idIABot, Integer idPersona, String nombre, String serie, String estado,
            String fechaCreacion, String fechaModifica) {
        this.IdExaBot = idExaBot;
        this.IdIABot = idIABot;
        this.IdPersona = idPersona;
        this.Nombre = nombre;
        this.Serie = serie;
        this.Estado = estado;
        this.FechaCreacion = fechaCreacion;
        this.FechaModifica = fechaModifica;
    }


    public FA_ExaBotDTO (String nombre, String estado){
        this.Nombre = nombre;
        this.Estado = estado;
    }


    public Integer getIdExaBot() {
        return IdExaBot;
    }
    public void setIdExaBot(Integer idExaBot) {
        this.IdExaBot = idExaBot;
    }
    public Integer getIdIABot() {
        return IdIABot;
    }
    public void setIdIABot(Integer idIABot) {
        this.IdIABot = idIABot;
    }
    public Integer getIdPersona() {
        return IdPersona;
    }
    public void setIdPersona(Integer idPersona) {
        this.IdPersona = idPersona;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }
    public String getSerie() {
        return Serie;
    }
    public void setSerie(String serie) {
        this.Serie = serie;
    }
    public String getEstado() {
        return Estado;
    }
    public void setEstado(String estado) {
        this.Estado = estado;
    }
    public String getFechaCreacion() {
        return FechaCreacion;
    }
    public void setFechaCreacion(String fechaCreacion) {
        this.FechaCreacion = fechaCreacion;
    }
    public String getFechaModifica() {
        return FechaModifica;
    }
    public void setFechaModifica(String fechaModifica) {
        this.FechaModifica = fechaModifica;
    }

    @Override
    public String toString (){
        return "\n" + getClass().getName()
             + "\n IdExaBot: " + getIdExaBot()
             + "\n IdIABot: " + getIdIABot()
             + "\n IdPersona: " + getIdPersona()
             + "\n Nombre: " + getNombre()
             + "\n Serie: " + getSerie()
             + "\n Estado: " + getEstado()
             + "\n FechaCreacion: " + getFechaCreacion()
             + "\n FechaModifica: " + getFechaModifica();
    }
}
