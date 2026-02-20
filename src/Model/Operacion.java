/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model;

/**
 *
 * @author gurpi
 */
public interface Operacion {

    void pagar(double monto);

    void retirar(double monto);

    double consultarSaldo();

    String getNumero();

}
