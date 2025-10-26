/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package est.ups.edu.ec.cedilloen_millermj_encriptacion;

/**
 *
 * @author Mateo Miller - Nicolas Cedillo
 */
public class EncriptacionDesplazamiento implements AlgoritmoEncriptamiento<String, Integer>{

    public EncriptacionDesplazamiento(){}
    
    @Override
    public String encriptar(String mensaje, Integer desplazamiento){

        System.out.println("ALGORITMO POR DESPLAZAMIENTO" + '\n');
        System.out.println("1 - Datos de entrada");
        System.out.println("Texto original: " + '\t' + mensaje);
        System.out.println("Desplazamiento: " + '\t' + desplazamiento);
        
        System.out.println("\n2 - Proceso");
        System.out.println("\nLetra Original" + '\t' + "Desplazamiento (+" + desplazamiento + ")");

        StringBuilder mensajeEncriptado = new StringBuilder();
        
        for(char c : mensaje.toCharArray()){
            int ascii = c;
            int aux = ascii;
                
            if (ascii < 88 || (ascii >= 97 && ascii < 120)){
                ascii += desplazamiento;
            }else{
                ascii -= (26 - desplazamiento);
            }
            
            System.out.println((char)(aux) + "\t\t" + (char)ascii);

            mensajeEncriptado.append((char) ascii);
            
        }

        System.out.println("\n3 - Salida");
        return mensajeEncriptado.toString();
    }
    
}
