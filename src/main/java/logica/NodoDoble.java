
package logica;

public class NodoDoble {
    private String dato;
    private NodoDoble nodoSiguiente;
    private NodoDoble nodoAnterior;
    
    public NodoDoble(String dato){
        this.dato=dato;
        this.nodoSiguiente=null;
        this.nodoAnterior=null;
    }
    public void setDato(String dato){
        this.dato=dato;
    }
    public String getDato(){
        return(dato);
    }
    public void setNodoSiguiente(NodoDoble nodoSiguiente){
        this.nodoSiguiente=nodoSiguiente;
    }
    public NodoDoble getNodoSiguiente(){
        return(nodoSiguiente);
    }
    public void setNodoAnterior(NodoDoble nodoAnterior){
        this.nodoAnterior=nodoAnterior;
    }
    public NodoDoble getNodoAnterior(){
        return (nodoAnterior);
    }
}
