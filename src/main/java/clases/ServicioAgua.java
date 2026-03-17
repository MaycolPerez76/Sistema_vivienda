
package clases;

public class ServicioAgua extends Servicio{
  
    private Medidor medidor;  

    public ServicioAgua() {
    }

    
    public ServicioAgua(Medidor medidor, int idServidor, String codigo, String nombre) {
        super(idServidor, codigo, nombre);
        this.medidor = medidor;
    }
  public Medidor obtenerMedidor(){
  return medidor;
  }

   
    @Override
  public double calcularMonto() {
  int consumo = medidor.calcularConsumoMensual();
  int monto = 0;
  
  if(consumo <= 15){
  monto = consumo * 409;   
  }
  else if (consumo <= 25){
  monto = (15 *409)+(10*822)+((consumo-15)*1100);
  }
  return monto;
  }
}
