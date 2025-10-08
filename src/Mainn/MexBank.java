
package Mainn;

import mexbank.CuentaAhorro;
import mexbank.TarjetaCredito;
import mexbank.TarjetaDebito;

public class MexBank {

    public static void main(String[] args) {
        TarjetaCredito t = new TarjetaCredito(100, 5000, "JP", 2222);
        t.apertura();
        System.out.println("================================================");
        t.depositar(5000);
        System.out.println("================================================");
        t.sumarinteres();
        System.out.println("================================================");
        TarjetaDebito td = new TarjetaDebito(15000,"JP", 3333);
        td.apertura();
        System.out.println("================================================");
        td.depositar(9900);
        System.out.println("================================================");
        td.retirar(1999);
        System.out.println("================================================");
        CuentaAhorro c = new CuentaAhorro(3500,"JP", 4444);
        c.apertura();
        System.out.println("=================================================");
        c.depositar(3000);
        System.out.println("=================================================");
        c.invertir();
        System.out.println("=================================================");
        }
    }
    
        