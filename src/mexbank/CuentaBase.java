
package mexbank;

public class CuentaBase {
    String nombre;
    int numcuenta;

    public CuentaBase(String nombre, int numcuenta) {
        this.nombre = nombre;
        this.numcuenta = numcuenta;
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
}
