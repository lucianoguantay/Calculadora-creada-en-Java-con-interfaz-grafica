
package logica;

public class ListaEnlazada {
    private Nodo cabeza;
    private int tamaño;
    
    public ListaEnlazada (){
        cabeza=null;
        tamaño=0;
    }
    public void setCabeza(Nodo cabeza){
        this.cabeza=cabeza;
    }
    public Nodo getCabeza(){
        return(cabeza);
    }
    public boolean listaVacia(){
        return (cabeza==null);
    }
    public void insertarFinal(String valor){
        Nodo nodoInsertar = new Nodo(valor);
        if (!listaVacia()){
            Nodo nodoRecorrer=cabeza;
            while(nodoRecorrer.getSiguiente()!=null){
                nodoRecorrer=nodoRecorrer.getSiguiente();
            }
            nodoRecorrer.setSiguiente(nodoInsertar);
            
        }else{
            cabeza=nodoInsertar;
        }tamaño++;
    }
    public void mostrar(){
        if (!listaVacia()){
            Nodo puntero = cabeza;
            int i = 0;
            while (puntero!=null){
                System.out.print( i + "[ " + puntero.getDato()+" ]--> ");
                puntero=puntero.getSiguiente();
                i++;
            }System.out.print("null \n");
        }else{
            System.out.println("ERROR LISTA VACIA");
        }
    }
}
