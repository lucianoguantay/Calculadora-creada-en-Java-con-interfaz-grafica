
package logica;

public class Nodo {
    private String dato;
    private Nodo siguiente;
    
    public Nodo (String dato){
        this.dato=dato;
        siguiente = null;
    }
    public void setDato(String dato){
        this.dato = dato;
    }
    public String getDato(){
        return dato;
    }
    public void setSiguiente(Nodo siguiente){
        this.siguiente=siguiente;
    }
    public Nodo getSiguiente(){
        return siguiente;
    }
}
