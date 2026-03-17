/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 * Define el servicio para television por cable.
 * @author mayco
 */
public class ServicioCableTV extends Servicio {
    private int monto;
    
    public ServicioCableTV() {
        
    }

    public ServicioCableTV(int monto) {
        this.monto = monto;
    }

    public ServicioCableTV(int monto, int idServicio, String codigo, String nombre) {
        super(idServicio, codigo, nombre);
        this.monto = monto;
    }
    
    
    
    
    @Override
    public double calcularMonto() {
        return monto;
    }
}
