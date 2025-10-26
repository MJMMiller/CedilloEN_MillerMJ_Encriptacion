/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est.ups.edu.ec.cedilloen_millermj_encriptacion;

/**
 *
 * @author Mateo Miller - Nicolas Cedillo
 */
public class Encriptador<T,K> {
    
    private AlgoritmoEncriptamiento<T,K> algoritmo;

    public Encriptador(AlgoritmoEncriptamiento<T,K> algoritmo) {
        this.algoritmo = algoritmo;
    }

    public T encriptar(T dato, K dato2) {
        return algoritmo.encriptar(dato, dato2);
    }
}
