
package logica;
import java.math.BigDecimal;
public abstract class CalcularExpresion {
    
    public static void pasarExpresionLista (ListaEnlazada Lista,String expresion){                     //Pasa toda la expresion a una lista separando numeros y operadores
        String numeroFormado="";
        char caracter;
        for (int i=0;i<expresion.length();i++){
            caracter = expresion.charAt(i);
            if (caracter =='-'){
                if (i==0 || "*/+-^(".contains(String.valueOf(expresion.charAt(i-1)))){              //Un numero negativo solo es si es el primer numero de la expresion o hay un tipo *-1
                    numeroFormado+=caracter;
                    continue;       //ESTA SENTENCIA HACE QUE SE OMITA TODO LO DE ABAJO Y SE SIGA A LA SIGUIENTE ITERACION: i+1
                }
            }
            if (Character.isDigit(caracter) || caracter=='.'){
                numeroFormado+=caracter;
            }else{
                if (!numeroFormado.isEmpty()){                             //Comparo si se esta formado un nuevo numero esto es para evitar colocar "" en el nodo
                    Lista.insertarFinal(numeroFormado);
                    numeroFormado="";
                }Lista.insertarFinal(String.valueOf(caracter));                    //Voy a trabajar con todos los datos del tipo string
            }
        }
        if (!numeroFormado.isEmpty()){                                      //Para insertar el ultimo numero que hay
            Lista.insertarFinal(numeroFormado);
        }
    }
    //Muestra jerarquia
    public static int jerarquia (String simbolo){
        switch (simbolo){
            case "√":
                return 4;
            case "^":
                return 3;
            case "*":
                return 2;
            case "/":
                return 2;
            case "+":
                return 1;
            case "-":
                return 1;
            case "(":
                return 0;
            default:
                return -1;
        }
    }
    //Algoritmo de Shunting Yard
    public static ListaEnlazada expresionPosfija(ListaEnlazada ListaExpresion){
        if (!ListaExpresion.listaVacia()){
            ListaEnlazada listaPosfija = new ListaEnlazada();
            PilaDinamica pilaOperadores = new PilaDinamica();
            Nodo puntero = ListaExpresion.getCabeza();
            while (puntero!=null){
                String elemento = puntero.getDato();
                int jerarquiaOperador = jerarquia(elemento);
                switch (elemento){
                    case "+":
                    case "-":
                    case "*":
                    case "/":
                    case "^":
                    case "√":
                        if (pilaOperadores.pilaVacia()){
                            pilaOperadores.apilar(elemento);
                        }else{
                            while (!pilaOperadores.pilaVacia() && jerarquiaOperador<=jerarquia(pilaOperadores.getTope().getDato())){
                                String operadorObtenido = pilaOperadores.desapilar();
                                listaPosfija.insertarFinal(operadorObtenido);
                            }
                            pilaOperadores.apilar(elemento);
                        }break;
                    case "(":
                        pilaOperadores.apilar(elemento);
                        break;
                    case ")":
                        while (!pilaOperadores.pilaVacia() && !pilaOperadores.getTope().getDato().equals("(")){
                            listaPosfija.insertarFinal(pilaOperadores.desapilar());
                        }
                        pilaOperadores.desapilar();                 //Para eliminar el parentesis de la Pila
                        break;
                    default:
                        listaPosfija.insertarFinal(elemento);
                        break; 
                }puntero = puntero.getSiguiente();
            }
            while (!pilaOperadores.pilaVacia()){                             //Al final se debe desapilar toda la pila
                listaPosfija.insertarFinal(pilaOperadores.desapilar());
            }
            return listaPosfija;
        }else{
            System.out.println("ERROR.. LISTA VACIA");
            return null;
        }
    }    
    public static boolean syntaxError(ListaEnlazada lista1){
        if (!lista1.listaVacia()){
            Nodo NodoAuxiliar = lista1.getCabeza();
            while (NodoAuxiliar.getSiguiente()!=null){
                if ("+-*/^".contains(NodoAuxiliar.getDato()) && "+-*/^".contains(NodoAuxiliar.getSiguiente().getDato())){
                    return false;
                }NodoAuxiliar=NodoAuxiliar.getSiguiente();
            }
            if ("+-/^".contains(NodoAuxiliar.getDato())){
                return false;
            }
            return true;
        }else{
            return true;
        }
    }
    
    public static double resultado(String expresionMatematica){
        ListaEnlazada listaExp = new ListaEnlazada();
        pasarExpresionLista(listaExp,expresionMatematica);
        ListaEnlazada listaposf = expresionPosfija(listaExp);
        if (!listaposf.listaVacia()){
            PilaDinamica pilaNumeros = new PilaDinamica();
            Nodo referencia = listaposf.getCabeza();
            double resultado = 0;
            while (referencia!=null){
                if ("+-/*^".contains(referencia.getDato())){
                    double numero2 = Double.parseDouble(pilaNumeros.desapilar());
                    double numero1 = Double.parseDouble(pilaNumeros.desapilar());
                    switch (referencia.getDato()){
                        case "+":
                            resultado = numero1+numero2;
                            break;
                        case "-":
                            resultado = numero1-numero2;
                            break;
                        case "*":
                            resultado = numero1*numero2;
                            break;
                        case "/":
                            resultado = numero1/numero2;
                            break;
                        case "^":
                            resultado = Math.pow(numero1, numero2);
                    }
                    pilaNumeros.apilar(String.valueOf(resultado));         //Lo convierto en string
 
                }else if (referencia.getDato().equals("√")){
                    double numero = Math.sqrt(Double.parseDouble(pilaNumeros.desapilar()));
                    pilaNumeros.apilar(String.valueOf(numero));
                }else{
                    pilaNumeros.apilar(referencia.getDato());               //Es un numero
                }
                referencia = referencia.getSiguiente();
            }
            return Double.parseDouble(pilaNumeros.desapilar());
        }else{
            System.out.println("Error lista vacia");
            return 0;
        }
        
    }
   
    
     
}
