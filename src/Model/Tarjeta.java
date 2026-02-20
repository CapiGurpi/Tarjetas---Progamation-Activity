/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author gurpi
 */
public class Tarjeta implements Operacion {

    protected String numero;
    protected String titular;
    protected double saldo;

    public Tarjeta(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    @Override
    public void pagar(double monto) {
        if (monto > 0 && saldo >= monto) {
            saldo -= monto;
            System.out.println("Pago realizado correctamente.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    @Override
    public void retirar(double monto) {
        if (monto > 0 && saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro realizado correctamente.");
        } else {
            System.out.println("No se puede retirar esa cantidad.");
        }
    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }

    @Override
    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }
}
