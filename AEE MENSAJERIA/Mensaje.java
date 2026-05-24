
import java.util.GregorianCalendar;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Alba Duran Bernal y Lucia Lopez Alonso
 */
public class Mensaje {

    // Atributos
    private String usuario;
    private GregorianCalendar fecha;
    private String ip;
    private String texto;
    private static final String APIPA = "169.254.0.1";

    // Constructor por defecto
    public Mensaje() {
        this.usuario = "System";
        this.fecha = new GregorianCalendar();
        this.ip = APIPA;
        this.texto = encripta("POR DEFECTO");
    }

    // Constructor
    public Mensaje(String usuario, String ip, String texto) {
        this.usuario = usuario;
        this.fecha = new GregorianCalendar();

        if (esValida(ip)) {
            this.ip = ip;
        } else {
            this.ip = APIPA;
        }
        
        if (texto != null) {
            this.texto = encripta(texto.toUpperCase());
        } else {
            this.texto = encripta("POR DEFECTO");
        }
    }

    //getters

    public String getFecha() {
        return String.format("%1$td/%1$tm/%1$tY", this.fecha);
    }

    public String getUsuario() {
        return this.usuario;
    }

    public String getIp() {
        return this.ip;
    }

    public String getTexto() {
        return desencripta(this.texto);
    }
   private boolean esValida(String ip) {
        // //Entorno:
        String plantillaIp;     
        boolean correcto;  

        // //Algoritmo:
        correcto = false;
        if (ip != null) {
            plantillaIp = "^((25[0-4]|2[0-4][0-9]|1[0-9][0-9]|[1-9][0-9]|[1-9])\\.){3}(25[0-4]|2[0-4][0-9]|1[0-9][0-9]|[1-9][0-9]|[1-9])$";
            correcto = ip.matches(plantillaIp);
        }//Fin Si
        
        return correcto;
    }
 
       private String encripta(String msg) {
    // Entorno
    String resultado = "";
    char letra;
    int i;
    
    //Algoritmo
    msg= reverse(msg.toUpperCase());
    for (i=0; i< msg.length();i++) {
        letra= msg.charAt(i);
        
        if(letra >= 'A' && letra <= 'Z'){
            letra = (char) (letra + 3);
            if (letra > 'Z'){
                letra = (char) (letra -26);
            }//Fin Si 
        }//Fin Si 
        resultado = resultado +letra;
    }
    return resultado;
}
       
       
       private String desencripta(String msg) {
        // //Entorno:
        String resultado;   
        char letra;         
        int i;              

        // //Algoritmo:
        resultado = "";

        for (i = 0; i < msg.length(); i++) {
            letra = msg.charAt(i);

            if (letra >= 'A' && letra <= 'Z') {
                letra = (char) (letra - 3); 
                
                if (letra < 'A') {
                    letra = (char) (letra + 26); 
                }//Fin Si
            }//Fin Si
            
            resultado = resultado + letra;
        }

        resultado = reverse(resultado);

        return resultado;
    }
       private static String reverse(String cad) {
        // //Entorno:
        String invertida;
        int i;

        // //Algoritmo:
        invertida = "";

        for (i = cad.length() - 1; i >= 0; i--) {
            invertida = invertida + cad.charAt(i);
        }

        return invertida;
    }
   }
