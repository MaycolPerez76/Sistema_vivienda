
package clases;

import interfaz.IServicio;


public abstract class Servicio implements IServicio {
 
    private int idServidor;
    private String codigo;
    private String nombre;

    public Servicio() {
    }

    public Servicio(int idServidor, String codigo, String nombre) {
        this.idServidor = idServidor;
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public int getIdServidor() {
        return idServidor;
    }

    public void setIdServidor(int idServidor) {
        this.idServidor = idServidor;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    
    
    @Override
    public String toString() {
        return "Servicio{" + "idServidor=" + idServidor +
                ", codigo=" + codigo + ", nombre=" + nombre + '}';
    }


    
    
    
}
