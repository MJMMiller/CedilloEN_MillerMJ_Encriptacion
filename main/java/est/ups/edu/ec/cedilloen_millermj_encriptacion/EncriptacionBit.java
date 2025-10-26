/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est.ups.edu.ec.cedilloen_millermj_encriptacion;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mateo
 */
public class EncriptacionBit implements AlgoritmoEncriptamiento<List<String>, String>{
    
    @Override
    public List<String> encriptar(List<String> mensaje, String clave) {

        // Mensajes en consola
        System.out.println("\nALGORITMO POR BIT" + '\n');
        System.out.println("1 - Datos de entrada");
        System.out.println("Texto original:" + "\t\t" + mensaje);
        System.out.println("Llave:" + "\t\t\t" + clave);

        System.out.println("\n2 - Proceso");
        System.out.println("\nCaracter" + '\t' + "ASCII" + "\t\t" + "Binario");
        //

        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave no puede ser nula o vacía");
        }

        // Obtencion del binario de mensaje
        String[] mensajeEnBinario = new String[mensaje.size()];
        for (int i = 0; i < mensaje.size(); i++) {
            char c = mensaje.get(i).charAt(0);
            int ascii = c;
            String binario = Integer.toBinaryString(ascii);
            mensajeEnBinario[i] = binario;
            System.out.println(c + "\t\t" + ascii + "\t\t" + binario);
        }
        ///

        System.out.println("\nCaracter" + '\t' + "ASCII" + "\t\t" + "Binario");

        // Verificacion de longitud de la clave y ajuste
        if (clave.length() < mensaje.size() || clave.length() > mensaje.size()) {
            clave = clave.repeat((mensaje.size() / clave.length()) + 1).substring(0, mensaje.size());
        }
        ///

        // Obtencion del binario de clave
        String[] claveEnBinario = new String[clave.length()];
        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);
            int ascii = c;
            String binario = Integer.toBinaryString(ascii);
            claveEnBinario[i] = binario;
            System.out.println(c + "\t\t" + ascii + "\t\t" + binario);
        }
        ///

        /// Metodo XOR
        System.out.println("\nProceso" + "\t\t" + "Resultado");
        
        String[] binarioFinal = new String[mensaje.size()];
        List<String> mensajeEncriptado = new ArrayList<>();
        
        for (int i = 0; i < mensajeEnBinario.length; i++){
            
            StringBuilder sb = new StringBuilder();
            StringBuilder mensajeEnString = new StringBuilder();

            for (int j = 0; j < mensajeEnBinario[i].length(); j++){

                if (mensajeEnBinario[i].charAt(j) == claveEnBinario[i].charAt(j)){
                    sb.append("0");
                }else{
                    sb.append("1");
                }
            }
            
            binarioFinal[i] = sb.toString();
            int ascii = Integer.parseInt(binarioFinal[i], 2);
            
            mensajeEnString.append(ascii);
            mensajeEncriptado.add(mensajeEnString.toString());

            System.out.println(binarioFinal[i] + "\t\t" + ascii);
        }
        System.out.println("\n3 - Salida");

        return mensajeEncriptado;
    }
}
