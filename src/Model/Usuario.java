/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author Maria liz
 */
public class Usuario extends Persona {
 private  String usuario;
 private String contraseña;

    public Usuario(String usuario, String contraseña,String nombre, String apellido,String documentoIdentidad, Date fechaExpedicionDoc,String tipoDocumento, Date fechaNacimiento, String direccion, String telefono, String edad, String email, String tipoSangre,String idPersona ) {
    super(idPersona, nombre, apellido,documentoIdentidad, fechaExpedicionDoc,tipoDocumento, fechaNacimiento, direccion, telefono, edad, email, tipoSangre);   
        this.usuario = usuario;
        this.contraseña = contraseña;
    }
 
}
