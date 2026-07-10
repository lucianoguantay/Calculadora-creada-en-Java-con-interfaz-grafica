
package logica;

public class ListaDobleEnlazada {
    private NodoDoble cabeza;
    private int tamaño;
    
    /*public ListaDobleEnlazada(){
        cabeza=null;
        tamaño=0;
    }
    public boolean listaVacia(){
        return (cabeza==null);
    }
    public void insertarFinal(String valor){
        NodoDoble nodoInsertar = new NodoDoble(valor);
        if (!listaVacia()){
            NodoDoble nodoRecorrer=cabeza;
            while(nodoRecorrer.getNodoSiguiente()!=null){
                nodoRecorrer=nodoRecorrer.getNodoSiguiente();
            }
            nodoRecorrer.setNodoSiguiente(nodoInsertar);
            nodoInsertar.setNodoAnterior(nodoRecorrer);
            tamaño++;
        }else{
            cabeza=nodoInsertar;
        }
    }
    public void pasarExpresionLista (String expresion){                     //Pasa toda la expresion a una lista separando numeros y operadores
        String numeroFormado="";
        char caracter;
        for (int i=0;i<expresion.length();i++){
            caracter = expresion.charAt(i);
            if (Character.isDigit(caracter)){
                numeroFormado+=caracter;
                System.out.println(numeroFormado);
            }else{
                if (!numeroFormado.isEmpty()){                             //Comparo si se esta formado un nuevo numero esto es para evitar colocar "" en el nodo
                    insertarFinal(numeroFormado);
                    numeroFormado="";
                }insertarFinal(String.valueOf(caracter));                    //Voy a trabajar con todos los datos del tipo string
            }
        }
        if (!numeroFormado.isEmpty()){                                      //Para insertar el ultimo numero que hay
            insertarFinal(numeroFormado);
        }
    }
    public void mostrar(){
        if (!listaVacia()){
            NodoDoble puntero = cabeza;
            int i = 0;
            while (puntero!=null){
                System.out.print( i + "[ " + puntero.getDato()+" ] <--> ");
                puntero=puntero.getNodoSiguiente();
                i++;
            }System.out.print("null \n");
        }else{
            System.out.println("ERROR LISTA VACIA");
        }
    }
    public boolean syntaxError(){
        if (!listaVacia()){
            NodoDoble NodoAuxiliar = cabeza;
            while (NodoAuxiliar.getNodoSiguiente()!=null){
                if (NodoAuxiliar.getDato().equals("+") || 
                    NodoAuxiliar.getDato().equals("-") || 
                    NodoAuxiliar.getDato().equals("*") ||
                    NodoAuxiliar.getDato().equals("/")) {
                    if (NodoAuxiliar.getNodoSiguiente().getDato().equals("+") || 
                        NodoAuxiliar.getNodoSiguiente().getDato().equals("-") || 
                        NodoAuxiliar.getNodoSiguiente().getDato().equals("*") ||
                        NodoAuxiliar.getNodoSiguiente().getDato().equals("/")){
                        return false;
                     }
                }NodoAuxiliar=NodoAuxiliar.getNodoSiguiente();
            }return true;
        }else{
            return true;
        }
    }
    /*public int resolver (NodoDoble punteroMedio){
        int result = 0;
        switch (punteroMedio.getDato()){
            case "+":
                result = Integer.parseInt(punteroMedio.getNodoAnterior().getDato())
                + Integer.parseInt(punteroMedio.getNodoSiguiente().getDato());
            case "-":
                result = Integer.parseInt(punteroMedio.getNodoAnterior().getDato())
                - Integer.parseInt(punteroMedio.getNodoSiguiente().getDato());
            case "*":
                result = Integer.parseInt(punteroMedio.getNodoAnterior().getDato())
                * Integer.parseInt(punteroMedio.getNodoSiguiente().getDato());
            case "/":
                result = Integer.parseInt(punteroMedio.getNodoAnterior().getDato())
                / Integer.parseInt(punteroMedio.getNodoSiguiente().getDato());
        }
        return result;
    }*/
    /*public int obtenerResultado(){
        if (!listaVacia()){
            NodoDoble Buscador = cabeza;
            NodoDoble Puntero = cabeza;
            ListaDobleEnlazada lista2 = new ListaDobleEnlazada();
            int resultado = 0;
            int resultadoFinal = 0;
            while (Buscador.getNodoSiguiente()!=null){
                if (Buscador.getDato().equals("+") || Buscador.getDato().equals("-")){            //Para separar en terminos
                    while(Puntero!=Buscador){
                        resultado = resolver (Puntero);
                        Puntero = Puntero.getNodoSiguiente();
                        } 
                    }
                    Puntero = Puntero.getNodoSiguiente();
                    lista2.insertarFinal(String.valueOf(resultado));
                    resultado=0;
                    switch (Buscador.getDato()){
                        case "+":
                            lista2.insertarFinal("+");
                        case "-":
                            lista2.insertarFinal("-");
                    }
                
                }
                Buscador = Buscador.getNodoSiguiente();
            }               //Hacer una funcion reutilizable
            Buscador=cabeza;
            while (Buscador.getNodoSiguiente()!=null){
                switch (Puntero.getDato()){
                    case "+":
                        resultadoFinal = Integer.parseInt(Puntero.getNodoAnterior().getDato())     //Convierto en enteros los datos de los nodo y opero 
                        +Integer.parseInt(Puntero.getNodoSiguiente().getDato());
                    case "-":
                        resultadoFinal = Integer.parseInt(Puntero.getNodoAnterior().getDato())
                        -Integer.parseInt(Puntero.getNodoSiguiente().getDato());
                }Puntero = Puntero.getNodoSiguiente();
        }
        return resultadoFinal;
        }else{
                System.out.println("Error Lista vacia");
                return 0;
            }
    }*/
}