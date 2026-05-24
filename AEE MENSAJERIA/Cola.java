
import java.util.LinkedList;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Alba Duran Bernal y Lucía López Alonso
 */
public class Cola {
    
    //Atributos
    private LinkedList<Object> tCola;
    
    //Algoritmo
    public Cola() {
        this.tCola = new LinkedList<>();
    }
    
    public void meterEnCola(Object obj) {
        tCola.addLast(obj);
    }
    
    public Object sacarDeCola() {
        if (esColaVacia()) {
        return null;
        }
        return tCola.removeFirst();
    }
    
    public boolean esColaVacia() {
        return tCola.isEmpty();
    }
}

