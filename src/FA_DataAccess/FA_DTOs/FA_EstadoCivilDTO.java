package FA_DataAccess.FA_DTOs;

public class FA_EstadoCivilDTO {
    private Integer IdEstadoCivil;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;

    public FA_EstadoCivilDTO () {}
    public FA_EstadoCivilDTO(Integer idEstadoCivil, String nombre, String descripcion, String estado,
            String fechaCreacion, String fechaModifica) {
        this.IdEstadoCivil = idEstadoCivil;
        this.Nombre = nombre;
        this.Descripcion = descripcion;
        this.Estado = estado;
        this.FechaCreacion = fechaCreacion;
        this.FechaModifica = fechaModifica;
    }

    public FA_EstadoCivilDTO(Integer idEstadoCivil, String nombre) {
        this.IdEstadoCivil = idEstadoCivil  ;
        this.Nombre = nombre;
    }

    public FA_EstadoCivilDTO(String nombre, String estado) {
        this.Nombre = nombre;
        this.Estado = estado; // si tu DTO tiene campo Estado
    }




    public Integer getIdEstadoCivil() {
        return IdEstadoCivil;
    }
    public void setIdEstadoCivil(Integer idEstadoCivil) {
        this.IdEstadoCivil = idEstadoCivil;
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
             + "\n IdEstadoCivil: " + getIdEstadoCivil()
             + "\n Nombre: " + getNombre()
             + "\n Descripcion: " + getDescripcion()
             + "\n Estado: " + getEstado()
             + "\n FechaCreacion: " + getFechaCreacion()
             + "\n FechaModifica: " + getFechaModifica();
    }
}
