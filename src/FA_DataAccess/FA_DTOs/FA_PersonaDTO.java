package FA_DataAccess.FA_DTOs;

public class FA_PersonaDTO {
    private Integer IdPersona;
    private Integer IdTipoPersona;
    private Integer IdSexo;
    private Integer IdEstadoCivil;
    private Integer IdEtnia;
    private String  Cedula;
    private String  Nombre;
    private String  Apellido;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;

    public FA_PersonaDTO(String cedula, String nombre, String apellido) {
        this.Cedula = cedula;
        this.Nombre = nombre;
        this.Apellido = apellido;
    }
    public FA_PersonaDTO (){}
    public FA_PersonaDTO(Integer idPersona, Integer idTipoPersona, Integer idSexo, Integer idEstadoCivil,
            Integer idEtnia, String cedula, String nombre, String apellido, String estado, String fechaCreacion,
            String fechaModifica) {
        this.IdPersona = idPersona;
        this.IdTipoPersona = idTipoPersona;
        this.IdSexo = idSexo;
        this.IdEstadoCivil = idEstadoCivil;
        this.IdEtnia = idEtnia;
        this.Cedula = cedula;
        this.Nombre = nombre;
        this.Apellido = apellido;
        this.Estado = estado;
        this.FechaCreacion = fechaCreacion;
        this.FechaModifica = fechaModifica;
    }

    



    public Integer getIdPersona() {
        return IdPersona;
    }
    public void setIdPersona(Integer idPersona) {
        this.IdPersona = idPersona;
    }
    public Integer getIdTipoPersona() {
        return IdTipoPersona;
    }
    public void setIdTipoPersona(Integer idTipoPersona) {
        this.IdTipoPersona = idTipoPersona;
    }
    public Integer getIdSexo() {
        return IdSexo;
    }
    public void setIdSexo(Integer idSexo) {
        this.IdSexo = idSexo;
    }
    public Integer getIdEstadoCivil() {
        return IdEstadoCivil;
    }
    public void setIdEstadoCivil(Integer idEstadoCivil) {
        this.IdEstadoCivil = idEstadoCivil;
    }
    public Integer getIdEtnia() {
        return IdEtnia;
    }
    public void setIdEtnia(Integer idEtnia) {
        this.IdEtnia = idEtnia;
    }
    public String getCedula() {
        return Cedula;
    }
    public void setCedula(String cedula) {
        this.Cedula = cedula;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }
    public String getApellido() {
        return Apellido;
    }
    public void setApellido(String apellido) {
        this.Apellido = apellido;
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
             + "\n IdPersona: " + getIdPersona()
             + "\n IdTipoPersona: " + getIdTipoPersona()
             + "\n IdSexo: " + getIdSexo()
             + "\n IdEstadoCivil: " + getIdEstadoCivil()
             + "\n IdEtnia: " + getIdEtnia()
             + "\n Cedula: " + getCedula()
             + "\n Nombre: " + getNombre()
             + "\n Apellido: " + getApellido()
             + "\n Estado: " + getEstado()
             + "\n FechaCreacion: " + getFechaCreacion()
             + "\n FechaModifica: " + getFechaModifica();
    }
}

