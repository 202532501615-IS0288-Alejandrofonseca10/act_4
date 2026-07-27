
public class Pila {
    private Nodo cima;   
    private int tamanio; 

    public Pila() {
        this.cima = null;
        this.tamanio = 0;
    }

  
    public void push(String simbolo, int linea, int columna) {
        Nodo nuevoNodo = new Nodo(simbolo, linea, columna);
        nuevoNodo.setSiguiente(cima);
        cima = nuevoNodo;
        tamanio++;
    }

    /**
     
     * @throws PilaVaciaException 
     */
    public Nodo pop() throws PilaVaciaException {
        if (isEmpty()) {
            throw new PilaVaciaException("Error de subdesbordamiento: Intento de hacer pop() en una pila vacía.");
        }
        Nodo nodoRemovido = cima;
        cima = cima.getSiguiente();
        tamanio--;
        return nodoRemovido;
    }

    /**
     * @throws PilaVaciaException 
     */
    public Nodo peek() throws PilaVaciaException {
        if (isEmpty()) {
            throw new PilaVaciaException("Error: Imposible ejecutar peek(), la pila está vacía.");
        }
        return cima;
    }

    /**
     */
    public boolean isEmpty() {
        return cima == null;
    }

    public int getTamanio() {
        return tamanio;
    }
}