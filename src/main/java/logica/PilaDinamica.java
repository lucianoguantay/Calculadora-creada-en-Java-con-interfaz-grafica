/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
public class PilaDinamica {
    private NodoPila tope;
    private int tamaño;
    
    public PilaDinamica(){
        tope = null;
        tamaño = 0;
    }
    public boolean pilaVacia(){
        return (tope==null);
    }
    public NodoPila getTope(){
        return tope;
    }
    public void apilar(String dato){
        NodoPila nodoInsertar = new NodoPila(dato);
        if (!pilaVacia()){
            NodoPila referencia = tope;
            nodoInsertar.setSiguiente(referencia);
            tope = nodoInsertar;
        }else{
            tope = nodoInsertar;
        }tamaño++;
    }
    public String desapilar(){
        if (!pilaVacia()){
            NodoPila nuevoTope = tope;
            String datoObtenido = tope.getDato();
            tope = nuevoTope.getSiguiente();
            tamaño--;
            return (datoObtenido);
        }else{
            System.out.println("ERROR PILA VACIA");
            return null;
        }
    }
}
