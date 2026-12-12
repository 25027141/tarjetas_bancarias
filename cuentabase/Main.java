package com.mycompany.cuentabase;

 // @Autor: GabrielRivera Rodón
 //=========    Prueban-f ========
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        /*
        ---------------------
        PRUEBA CUENTA AHORRO
        ---------------------
         */
        CuentaAhorro cuenta = new CuentaAhorro(2, "Indra", "Robalo", 1200);
        cuenta.invertir();
        System.out.println("Saldo ahorro: " + cuenta.getMontoActual());

    
    /*
        -----------------------
        PRUEBA TARJETA CRÉDITO
        -----------------------
     */
    TarjetaCredito tarjeta = new TarjetaCredito(2, "Indra", "Robalo", -1000, 5000);

    tarjeta.sumaInteres();

    System.out.println ("Saldo credito: " + tarjeta.getMontoActual());

      /*
        ---------------------
        PRUEBA TARJETA DÉBITO
        ---------------------
        */
TarjetaDebito miCuenta = new TarjetaDebito(1, "Indra", "Robalo", 500);
miCuenta.retirar(100);
System.out.println("Saldo debito: " + miCuenta.getMontoActual());
}
}


