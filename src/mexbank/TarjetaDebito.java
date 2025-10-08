
package mexbank;

// TarjetaDebito.java
public class TarjetaDebito extends CuentaBase {

   private double montoact;

    public TarjetaDebito(double montoact, String nombre, int numcuenta) {
        super(nombre, numcuenta);
        this.montoact = montoact;
    }

    public double getMontoact() {
        return montoact;
    }

    public void setMontoact(double montoact) {
        this.montoact = montoact;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumcuenta() {
        return numcuenta;
    }

    public void setNumcuenta(int numcuenta) {
        this.numcuenta = numcuenta;
    }
    
    public void apertura(){
        System.out.println("Bienvenido: "+nombre);
        System.out.println("Tu tarjeta de debito ha sido creada...");
    }
    public void depositar(double cantidad){
        System.out.println("\"D E P O S I T A R\"");
        System.out.println("Tu Saldo actual es: "+montoact);
        montoact=montoact+cantidad;
        System.out.println(cantidad+" Depositado correctamente");
        System.out.println("Tu Saldo es: "+montoact);
    }
    public void retirar(double cantidad){
        montoact=montoact-cantidad;
        System.out.println("\"R E T I R A R\"");
        System.out.println(cantidad+" Reirado correctamente");
        System.out.println("Tu Saldo es: "+montoact);
        System.out.println("Buen dia :)");
        
    }
}

