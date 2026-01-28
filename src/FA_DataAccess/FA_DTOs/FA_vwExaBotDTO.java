package FA_DataAccess.FA_DTOs;

public class FA_vwExaBotDTO {
    private Integer IdExaBot;
    private String  ExaBotNombre;
        private String  Serie;
        private String  IANombre;
    private Integer IdPersona;
    private String  Cedula;
    private String  PersonaNombre;
    private String  PersonaApellido;
    private String  TipoPersona;
    private String  Sexo;
    private String  EstadoCivil;
    private String  Etnia;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;

    public FA_vwExaBotDTO () {}
    public FA_vwExaBotDTO(Integer idExaBot, String exaBotNombre, String serie, String iANombre, Integer idPersona,
            String cedula, String personaNombre, String personaApellido, String tipoPersona, String sexo,
            String estadoCivil, String etnia, String estado, String fechaCreacion, String fechaModifica) {
        this.IdExaBot = idExaBot;
        this.ExaBotNombre = exaBotNombre;
        this.Serie = serie;
        this.IANombre = iANombre;
        this.IdPersona = idPersona;
        this.Cedula = cedula;
        this.PersonaNombre = personaNombre;
        this.PersonaApellido = personaApellido;
        this.TipoPersona = tipoPersona;
        this.Sexo = sexo;
        this.EstadoCivil = estadoCivil;
        this.Etnia = etnia;
        this.Estado = estado;
        this.FechaCreacion = fechaCreacion;
        this.FechaModifica = fechaModifica;
    }

    public Integer getIdExaBot() {
        return IdExaBot;
    }
    public void setIdExaBot(Integer idExaBot) {
        this.IdExaBot = idExaBot;
    }
    public String getExaBotNombre() {
        return ExaBotNombre;
    }
    public void setExaBotNombre(String exaBotNombre) {
        this.ExaBotNombre = exaBotNombre;
    }
    public String getSerie() {
        return Serie;
    }
    public void setSerie(String serie) {
        this.Serie = serie;
    }
    public String getIANombre() {
        return IANombre;
    }
    public void setIANombre(String iANombre) {
        this.IANombre = iANombre;
    }
    public Integer getIdPersona() {
        return IdPersona;
    }
    public void setIdPersona(Integer idPersona) {
        this.IdPersona = idPersona;
    }
    public String getCedula() {
        return Cedula;
    }
    public void setCedula(String cedula) {
        this.Cedula = cedula;
    }
    public String getPersonaNombre() {
        return PersonaNombre;
    }
    public void setPersonaNombre(String personaNombre) {
        this.PersonaNombre = personaNombre;
    }
    public String getPersonaApellido() {
        return PersonaApellido;
    }
    public void setPersonaApellido(String personaApellido) {
        this.PersonaApellido = personaApellido;
    }
    public String getTipoPersona() {
        return TipoPersona;
    }
    public void setTipoPersona(String tipoPersona) {
        this.TipoPersona = tipoPersona;
    }
    public String getSexo() {
        return Sexo;
    }
    public void setSexo(String sexo) {
        this.Sexo = sexo;
    }
    public String getEstadoCivil() {
        return EstadoCivil;
    }
    public void setEstadoCivil(String estadoCivil) {
        this.EstadoCivil = estadoCivil;
    }
    public String getEtnia() {
        return Etnia;
    }
    public void setEtnia(String etnia) {
        this.Etnia = etnia;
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
    public String toString () {
        return "\n" + getClass().getName()
             + "\n IdExaBot: " + getIdExaBot()
             + "\n ExaBotNombre: " + getExaBotNombre()
             + "\n Serie: " + getSerie()
             + "\n IANombre: " + getIANombre()
             + "\n IdPersona: " + getIdPersona()
             + "\n Cedula: " + getCedula()
             + "\n PersonaNombre: " + getPersonaNombre()
             + "\n PersonaApellido: " + getPersonaApellido()
             + "\n TipoPersona: " + getTipoPersona()
             + "\n Sexo: " + getSexo()
             + "\n EstadoCivil: " + getEstadoCivil()
             + "\n Etnia: " + getEtnia()
             + "\n Estado: " + getEstado()
             + "\n FechaCreacion: " + getFechaCreacion()
             + "\n FechaModifica: " + getFechaModifica();
    }
}

