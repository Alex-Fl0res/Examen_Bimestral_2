package FA_DataAccess.FA_DTOs;

public class FA_TipoPersonaDTO {
    private Integer IdTipoPersona;
    private String  Nombre;
    private String  Descripcion;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;

    public FA_TipoPersonaDTO (){}
    public FA_TipoPersonaDTO(Integer idTipoPersona, String nombre, String descripcion, String estado,
            String fechaCreacion, String fechaModifica) {
        this.IdTipoPersona = idTipoPersona;
        this.Nombre = nombre;
        this.Descripcion = descripcion;
        this.Estado = estado;
        this.FechaCreacion = fechaCreacion;
        this.FechaModifica = fechaModifica;
    }

    public FA_TipoPersonaDTO(Integer idTipoPersona, String nombre) {
        this.IdTipoPersona = idTipoPersona;
        this.Nombre = nombre;
    }

    public FA_TipoPersonaDTO(String nombre, String estado) {
        this.Nombre = nombre;
        this.Estado = estado; // si tu DTO tiene campo Estado
    }




    public Integer getIdTipoPersona() {
        return IdTipoPersona;
    }
    public void setIdTipoPersona(Integer idTipoPersona) {
        this.IdTipoPersona = idTipoPersona;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }
    public String getDescripcion() {
        return Descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.Descripcion = descripcion;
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
             + "\n IdTipoPersona: " + getIdTipoPersona()
             + "\n Nombre: " + getNombre()
             + "\n Descripcion: " + getDescripcion()
             + "\n Estado: " + getEstado()
             + "\n FechaCreacion: " + getFechaCreacion()
             + "\n FechaModifica: " + getFechaModifica();
    }


}

