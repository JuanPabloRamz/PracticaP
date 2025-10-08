
package mexbank;

// TarjetaCredito.java
public class TarjetaCredito extends CuentaBase { 
    private double montoact;
    private double deuda;

    public TarjetaCredito(double montoact, double deuda, String nombre, int numcuenta) {
        super(nombre, numcuenta);
        this.montoact = montoact;
        this.deuda = deuda;
    }

    public double getMontoact() {
        return montoact;
    }

    public void setMontoact(double montoact) {
        this.montoact = montoact;
    }

    public double getDeuda() {
        return deuda;
    }

    public void setDeuda(double deuda) {
        this.deuda = deuda;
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
        System.out.println("Tu tarjeta de credito ha sido creada...");
    }
    public void depositar(double cantidad){
        System.out.println("\"D E P O S I T A R\"");
        System.out.println("Tu Saldo actual es: "+montoact);
        montoact=montoact+cantidad;
        System.out.println(cantidad+" Depositado correctamente");
        System.out.println("Tu Saldo es: "+montoact);
    }
    public void sumarinteres(){
        deuda=deuda+((this.montoact/100)*15);
        System.out.println("\"S U M A N D O  I N T E R E S...\"");
        System.out.println("Tu deuda es: "+deuda);
    }
}