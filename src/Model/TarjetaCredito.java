/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author gurpi
 */
public class TarjetaCredito extends Tarjeta {

    private double limiteCredito;

    public TarjetaCredito(String numero, String titular, double saldoInicial, double limiteCredito) {
        super(numero,titular,saldoInicial);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void pagar(double monto) {
        if (monto > 0 && (saldo + limiteCredito) >= monto) {
            saldo -= monto;
            System.out.println("Pago con tarjeta de crédito realizado.");
        } else {
            System.out.println("Límite de crédito insuficiente.");
        }
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
}
