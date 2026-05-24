/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Alba Duran Bernak y Lucia Lopez Alonso 
 */
public class Mensajeria {

    public static void main(String[] args) {
        //Entorno
        byte opcion;
        Cola colaMensaje;
        Mensaje mensajeInstantaneo;
        Mensaje mensajePersonalizado;   
        Mensaje mensajeRecibido;
        String usuario;
        String IP;
        String texto;
        String confirmacion; 
        
        //Algoritmo
        colaMensaje = new Cola();
        
        do {
            System.out.println("Aplicacion mensajeria");
            System.out.println("1. Envio instantaneo.");
            System.out.println("2. Enviar mensaje.");
            System.out.println("3. Recibir mensaje.");
            System.out.println("4. Salir");
            System.out.println("Introduce una opcion: ");
            
            opcion = (byte) Leer.datoShort();

            switch (opcion) { 

                case 1:
                    // Envio instantaneo
                    mensajeInstantaneo = new Mensaje();
                    colaMensaje.meterEnCola(mensajeInstantaneo);
                    System.out.println("Se ha añadido el mensaje a la cola");
                    break;

                case 2:
                    // Enviar mensaje
                    do {
                        System.out.println("Introduce el usuario:");
                        usuario = Leer.dato();
                    } while (usuario.isEmpty());

                    
                        System.out.println("Introduce la IP:");
                        IP = Leer.dato();
                   

                   do {
                     System.out.println("Introduce el texto");
                     texto = Leer.dato();
                  } while (texto.isEmpty());
                    texto = texto.toUpperCase();
                    
                    mensajePersonalizado = new Mensaje(usuario, IP, texto);
                    colaMensaje.meterEnCola(mensajePersonalizado);
                    System.out.println("Mensaje en la cola");
                    break;
                    
                case 3:
                    if (colaMensaje.esColaVacia()){
                        System.out.println("No hay mas mensajes");
                    } else {
                        mensajeRecibido = (Mensaje) colaMensaje.sacarDeCola();
                        
                        System.out.println("Se ha recibido el mensaje:");
                        System.out.println("Usuario: " + mensajeRecibido.getUsuario());
                        System.out.println("Fecha: " + mensajeRecibido.getFecha());
                        System.out.println("IP: " + mensajeRecibido.getIp());
                        System.out.println("Texto: " + mensajeRecibido.getTexto());
                    }
                    break;

                case 4:
                    if (!colaMensaje.esColaVacia()) {
                        System.out.println("Hay mensajes pendientes de recibir ¿Salir de todas formas? (S/N)");
                        confirmacion = Leer.dato();
        
                        if (!confirmacion.equalsIgnoreCase("S")) {
                            opcion = 0; 
                            System.out.println("Cancelando salida");
                        }//Fin Si
                    }//Fin Si
                    break;
                
                default:
                    System.out.println("No válida.");
                    break;
            } 
            
        } while (opcion != 4);

        System.out.println("Fin del programa.");
    }
}