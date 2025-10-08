
package mexbank;

// CuentaAhorro.java
public class CuentaAhorro extends CuentaBase {
        private double montoact;

    public CuentaAhorro(double montoact, String nombre, int numcuenta) {
        super(nombre, numcuenta);
        this.montoact = montoact;
    }
    public void apertura(){
        System.out.println("Bienvenido: "+nombre);
        System.out.println("Tu cuenta de ahorro ha sido creada...");
    }
    public void depositar(double cantidad){
        System.out.println("\"D E P O S I T A R\"");
        System.out.println("Tu Saldo actual es: "+montoact);
        montoact=montoact+cantidad;
        System.out.println(cantidad+" Depositado correctamente");
        System.out.println("Tu Saldo es: "+montoact);
    }
    public void invertir(){
        System.out.println("\"I N V I R T I E N D O...\"");
        System.out.println("Tu Saldo actual es: "+montoact);
        montoact=montoact+((this.montoact/100)*10);
        System.out.println("Tu Saldo depues de invertir es: "+montoact);
    }
}

