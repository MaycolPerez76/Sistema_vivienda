
package clases;


public class ServicioInternet extends Servicio {
private int monto;

    public ServicioInternet() {
    }

    public ServicioInternet(int monto) {
        this.monto = monto;
    }

    public ServicioInternet(int monto, int idServidor, String codigo, String nombre) {
        super(idServidor, codigo, nombre);
        this.monto = monto;
    }

    @Override
    public double calcularMonto() {
        return monto; 
}
    
}
