
package clases;


public class ServicioElectricidad extends Servicio {
   
    private Medidor medidor;

    public ServicioElectricidad() {
    }

    public ServicioElectricidad(Medidor medidor) {
        this.medidor = medidor;
    }

    public ServicioElectricidad(Medidor medidor, int idServidor, String codigo, String nombre) {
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
  
     if(consumo <= 140){
     monto = consumo * 56;   
     }
     else if (consumo <= 195){
     monto = (140*56)+((consumo-140)*63);
     }
     else if (consumo<= 250){
     monto = (140*56)+(55*63)+((consumo-195)*73);
     }
     else if (consumo<= 370){
     monto = (140*56)+(55*63)+(55*73)+((consumo-250)*85);
     }
      else {
     monto = (140*56)+(55*63)+(55*73)+(120*85)+((consumo-370)*99);
     }
     return monto; 
    
    }
 
 
}
