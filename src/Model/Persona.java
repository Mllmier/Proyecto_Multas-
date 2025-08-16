
package Model;

import java.util.Date;

/**
 *
 * @author Maria liz
 */
public class Persona   {
   private String idPersona;
   private String nombre;
   private String apellido;
   private String tipoDocumento;
   private String documentoIdentidad;
   private Date fechaNacimiento;
   private String direccion;
   private String telefono;
   private String edad;
   private String email;
   private String tipoSangre;
   private Date fechaExpedicionDoc;
   private String contraseña;

    public Persona(String idPersona, String nombre, String apellido,String tipoDocumento, Date fechaExpedicionDoc,String documentoIdentidad, Date fechaNacimiento, String direccion, String telefono, String edad, String email, String tipoSangre){ 
       
        this.idPersona = idPersona;
        this.fechaExpedicionDoc=fechaExpedicionDoc;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.edad = edad;
        this.email = email;
        this.tipoSangre = tipoSangre;
        this.documentoIdentidad=documentoIdentidad;
        this.tipoDocumento=tipoDocumento;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }
   
   
   
}
