/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

public class NodoPila {
    private String dato;
    private NodoPila siguiente;
    
    public NodoPila(String dato){
        this.dato=dato;
        siguiente=null;
    }
    public void setDato(String dato){
        this.dato=dato;
    }
    public String getDato(){
        return(dato);
    }
    public void setSiguiente(NodoPila siguiente){
        this.siguiente=siguiente;
    }
    public NodoPila getSiguiente(){
        return(siguiente);
    }
}
