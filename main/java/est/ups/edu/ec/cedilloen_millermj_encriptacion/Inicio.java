/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package est.ups.edu.ec.cedilloen_millermj_encriptacion;

import java.util.List;

/**
 *
 * @author Maateo Miller - Nicolas Cedillo
 */
public class Inicio {

    public static void main(String[] args) {
        testDesplazamiento();
        testBit();
    }
    
    public static void testDesplazamiento(){
        Encriptador <String, Integer> encriptador = new Encriptador<>(new EncriptacionDesplazamiento());
        String mensaje  = "HELLO";
        int desplazamiento = 3;
        String mensajeEncriptado = encriptador.encriptar(mensaje, desplazamiento);
        System.out.println(mensajeEncriptado);
    }

    public static void testBit(){
        Encriptador <List<String>, String> encriptador = new Encriptador<>(new EncriptacionBit());
        List<String> mensaje  = List.of("H","E","L","L","O");
        String clave = "KEY";
        List<String> mensajeEncriptado = encriptador.encriptar(mensaje, clave);
        System.out.println(mensajeEncriptado);
    }
}
