package aed;

import java.util.ArrayList;
import java.util.Comparator;

public class HeapsTraslado {
    private ArrayList<Traslado> heapPorGanancia;
    private ArrayList<Traslado> heapPorTiempo;
    private Comparator<Traslado> comparadorPorGanancia;
    private Comparator<Traslado> comparadorPorTiempo;

    // Complejidad HeapsTraslado :: O(1)
    public HeapsTraslado() {
        //Inicializando los arrays
        heapPorGanancia = new ArrayList<>(0); 
        heapPorTiempo = new ArrayList<>(0); 

        // Creación del comparador por ganancia
        comparadorPorGanancia = Comparator.comparing(Traslado::gananciaNeta); 
        comparadorPorGanancia = comparadorPorGanancia.reversed();
        comparadorPorGanancia = comparadorPorGanancia.thenComparing(Traslado::id); 
        comparadorPorGanancia = comparadorPorGanancia.reversed();
        
        // Creación del comparador por tiempo
        comparadorPorTiempo = Comparator.comparing(Traslado::timestamp); 
        comparadorPorTiempo = comparadorPorTiempo.reversed(); 
        comparadorPorTiempo = comparadorPorTiempo.thenComparing(Traslado::id); 
    }


    //Complejidad HeapsTraslado :: O(t)
    public HeapsTraslado(Traslado[] array) {
        heapPorGanancia = new ArrayList<>(array.length); 
        heapPorTiempo = new ArrayList<>(array.length); 

        // Agrego los elementos al array de heapPorGanancia y heapPorTiempo para después ordenarlo
        for (int i = 0; i < array.length; i++) { 
            array[i].setIndiceAHeapAntiguedad(i); 
            array[i].setIndiceAHeapGanancia(i); 
            this.heapPorGanancia.add(array[i]); 
            this.heapPorTiempo.add(array[i]); 
        }

        // Creación del comparador por ganancia
        comparadorPorGanancia = Comparator.comparing(Traslado::gananciaNeta); 
        comparadorPorGanancia = comparadorPorGanancia.reversed(); 
        comparadorPorGanancia = comparadorPorGanancia.thenComparing(Traslado::id); 
        comparadorPorGanancia = comparadorPorGanancia.reversed(); 

        // Creación del comparador por tiempo
        comparadorPorTiempo = Comparator.comparing(Traslado::timestamp); 
        comparadorPorTiempo = comparadorPorTiempo.reversed(); 
        comparadorPorTiempo = comparadorPorTiempo.thenComparing(Traslado::id); 

        // Ordenarlos usando el heapify
        floydGanancia(); 
        floydTiempo(); 
    }


    // Complejidad floydGanancia :: O (n)
    private void floydGanancia() {
        for (int i = this.length() / 2 + 1; i >= 0; i--) { 
            this.bajarGanancia(i); 
        }
    }
    

    //Complejidad floydTiempo :: O(n)
    private void floydTiempo() {
        for (int i = this.length() / 2 + 1; i >= 0; i--) {
            this.bajarTiempo(i);
        }
    }


    // Complejidad proximoPorGanancia :: O(1)
    public Traslado proximoPorGanancia() {
        if (this.heapPorGanancia.size() > 0) { 
            return this.heapPorGanancia.get(0); 
        }
        return null; 
    }


    // Complejidad proximoPorTiempo :: O(1)
    public Traslado proximoPorTiempo() {
        if (this.heapPorTiempo.size() > 0) { 
            return this.heapPorTiempo.get(0); 
        }
        return null; 
    }


    // Complejidad encolar :: O(log n)
    public void encolar(Traslado element) {
        Traslado elementoNuevo = new Traslado(element);
        this.heapPorGanancia.add(elementoNuevo); 
        this.heapPorTiempo.add(elementoNuevo); 

        elementoNuevo.setIndiceAHeapAntiguedad(this.length() - 1);
        elementoNuevo.setIndiceAHeapGanancia(this.length() - 1);
        
        // Ordenarlo
        this.subirElementoGanancia(this.heapPorGanancia.size() - 1); 
        this.subirElementoTiempo(this.heapPorGanancia.size() - 1); 
    }


    // Complejidad desencolarPorGanancia :: O(log n)
    public Traslado desencolarPorGanancia() {
        return this.eliminarGanancia(0); 
    }


    // Complejidad desencolarPorTiempo :: O(log n)
    public Traslado desencolarPorTiempo() {
        return this.eliminarTiempo(0); 
    }


    // Complejidad lenght :: O(1)
    public int length() {
        // Tendrían los mismos elementos el heap de tiempo y ganancia
        return this.heapPorGanancia.size();  
    }


    // Complejidad subirElementoGanancia :: O(log n)
    private void subirElementoGanancia(int posicion) {
        int positionParent = calcularPosicionPadre(posicion); 
        while (posicion != 0 && prioridadMayorQuePadrePorGanancia(posicion)) { 
            swapGanancia(posicion, positionParent); 
            posicion = positionParent; 
            positionParent = calcularPosicionPadre(posicion); 
        }   
    }


    // Complejidad prioridadMayorQuePadrePorGanancia :: O(1)
    private boolean prioridadMayorQuePadrePorGanancia(int positionElement) {
        //Si el elemento es menor que el parent, debe de devolver numero negativo
        int positionPadre = calcularPosicionPadre(positionElement); 
        return comparadorPorGanancia.compare(this.heapPorGanancia.get(positionElement), this.heapPorGanancia.get(positionPadre)) > 0; 
    }


    // Complejidad swapGanancia :: O(1)
    private void swapGanancia(int position1, int position2) {
        // Guardamos los traslados a swapear
        Traslado guardarPosicion1 = this.heapPorGanancia.get(position1); 
        Traslado guardarPosicion2 = this.heapPorGanancia.get(position2); 

        // Ponemos sus nuevas posiciones
        guardarPosicion1.setIndiceAHeapGanancia(position2); 
        guardarPosicion2.setIndiceAHeapGanancia(position1); 

        this.heapPorGanancia.set(position1, this.heapPorGanancia.get(position2)); 
        this.heapPorGanancia.set(position2, guardarPosicion1); 
    }


    // Complejidad swapTiempo :: O(1)
    private void swapTiempo(int position1, int position2) {
        // Falta adaptar los handles todavia del heap por tiempo
        Traslado guardarPosicion1 = this.heapPorTiempo.get(position1); 
        Traslado guardarPosicion2 = this.heapPorTiempo.get(position2); 

        // Ponemos sus nuevas posiciones
        guardarPosicion1.setIndiceAHeapAntiguedad(position2); 
        guardarPosicion2.setIndiceAHeapAntiguedad(position1); 

        this.heapPorTiempo.set(position1, this.heapPorTiempo.get(position2)); 
        this.heapPorTiempo.set(position2, guardarPosicion1); 
    }


    // Complejidad subirElementoTiempo :: O(log n)
    private void subirElementoTiempo(int posicion) {
        int positionParent = calcularPosicionPadre(posicion); 
        while (posicion != 0 && prioridadMayorQuePadrePorTiempo(posicion)) { 
            swapTiempo(positionParent, posicion); 
            posicion = positionParent; 
            positionParent = calcularPosicionPadre(posicion); 
        }
    }


    // Complejidad prioridadMayorQuePadrePorTiempo :: O(1)
    private boolean prioridadMayorQuePadrePorTiempo(int positionElement) {
        // Si el elemento es menor que el parent, debe de devolver numero negativo
        int positionPadre = calcularPosicionPadre(positionElement); 
        return comparadorPorTiempo.compare(this.heapPorTiempo.get(positionElement), this.heapPorTiempo.get(positionPadre)) > 0; 
    }


    // Complejidad eliminarGanancia :: O(log n)
    private Traslado eliminarGanancia(int index) {
        Traslado returnValue = this.heapPorGanancia.get(index); 
        int indexTiempo = returnValue.obtenerIndexAHeapAntiguedad(); 
        // Forzamos a que ambos estén en la ultima posición para evitar perdida de información
        swapGanancia(index, this.length() - 1); 

        swapTiempo(indexTiempo, this.length() - 1); 

        // Borramos los valores
        this.heapPorGanancia.remove(this.heapPorGanancia.size() - 1); 
        this.heapPorTiempo.remove(this.heapPorTiempo.size() - 1);  

        // Ajustamos los heaps
        if (index >= length() && indexTiempo >= length()) { 
            return returnValue;
        }
        if (index >= length()) { 
            this.moverTiempo(indexTiempo);  
        } else if (indexTiempo >= length()) {
            this.moverGanancia(index); 
        } else {    
            this.moverGanancia(index); 
            this.moverTiempo(indexTiempo); 
        }
        
        return returnValue; 
    }


    // Complejidad eliminarTiempo :: O(log n)
    private Traslado eliminarTiempo(int index) {
        Traslado returnValue = this.heapPorTiempo.get(index); 
        int indexGanancia = returnValue.obtenerIndiceAHeapGanancia(); 

        // Forzamos a que ambos sean 0
        swapTiempo(index, this.length() - 1); 
        swapGanancia(indexGanancia, this.length() - 1);

        // Borramos los valores
        this.heapPorGanancia.remove(this.heapPorGanancia.size() - 1);
        this.heapPorTiempo.remove(this.heapPorTiempo.size() - 1); 

        if (index >= length() && indexGanancia >= length()) { 
            return returnValue;
        }

        // Ajustamos los heaps
        if (index >= length()) { 
            this.moverGanancia(indexGanancia);
        } else if (indexGanancia >= length()) {
            this.moverTiempo(index); 
        } else {
            this.moverGanancia(indexGanancia); 
            this.moverTiempo(index); 
        }
        return returnValue;
    }


    // Complejidad moverGanancia O(log n)
    private void moverGanancia(int index) {
        if (index == 0) { 
            bajarGanancia(index); 
        } else if (prioridadDeAlgunHijoEsMayorGanancia(index)) { 
            bajarGanancia(index); 
        } else {
            subirElementoGanancia(index); 
        }
    }


    // Complejidad moverTiempo :: O(log n)
    private void moverTiempo(int index) {
        if (index == 0) { 
            bajarTiempo(index);
        } else if (prioridadDeAlgunHijoEsMayorTiempo(index)) { 
            bajarTiempo(index); 
        } else {
            subirElementoTiempo(index); 
        }
    }


    // Complejidad bajarGanancia :: O(log n)
    private void bajarGanancia(int index) {
        while (!this.esHoja(index) && this.prioridadDeAlgunHijoEsMayorGanancia(index)) { 
            if (tieneHijoIzquierdo(index) && !tieneHijoDerecho(index)) { 
                swapGanancia(index, calcularPosicionHijoIzquierdo(index)); 
                index =calcularPosicionHijoIzquierdo (index);
            } else if (comparadorPorGanancia.compare(this.heapPorGanancia.get(calcularPosicionHijoIzquierdo(index)), this.heapPorGanancia.get(calcularPosicionHijoDerecho(index))) > 0) 
            {  
                swapGanancia(index, calcularPosicionHijoIzquierdo(index)); 
                index = calcularPosicionHijoIzquierdo(index);                              
            } else {
                swapGanancia(index, calcularPosicionHijoDerecho(index)); 
                index = calcularPosicionHijoDerecho(index); 
            }
        }
    }


    // Complejidad bajarTiempo :: O(log n) 
    private void bajarTiempo(int index) {
        while (!this.esHoja(index) && this.prioridadDeAlgunHijoEsMayorTiempo(index)) {
            if (tieneHijoIzquierdo(index) && !tieneHijoDerecho(index)) {
                swapTiempo(index, calcularPosicionHijoIzquierdo(index));
                index =calcularPosicionHijoIzquierdo (index);
            } else if (comparadorPorTiempo.compare(this.heapPorTiempo.get(calcularPosicionHijoIzquierdo(index)), this.heapPorTiempo.get(calcularPosicionHijoDerecho(index))) > 0) {
                swapTiempo(index, calcularPosicionHijoIzquierdo(index));
                index = calcularPosicionHijoIzquierdo(index);
            } else {
                swapTiempo(index, calcularPosicionHijoDerecho(index));
                index = calcularPosicionHijoDerecho(index);
            }
        }
    }


    // Complejidad prioridadDeAlgunHijoEsMayorGanancia :: O(1)
    private boolean prioridadDeAlgunHijoEsMayorGanancia(int position) {
        boolean res = false; 
        if (tieneHijoDerecho(position)){ 
            Traslado valueRightChild = heapPorGanancia.get(calcularPosicionHijoDerecho(position));
            Traslado valuePosition = heapPorGanancia.get(position); 
            if (comparadorPorGanancia.compare(valueRightChild, valuePosition) > 0) { 
                res = true; 
            }
        }
        if (tieneHijoIzquierdo(position)) { 
            Traslado valueLeftChild = heapPorGanancia.get(calcularPosicionHijoIzquierdo(position)); 
            Traslado valuePosition = heapPorGanancia.get(position); 
            if (comparadorPorGanancia.compare(valueLeftChild, valuePosition) > 0) { 
                res = true; 
            }
        }
        return res; 
    }


    // Complejidad prioridadDeAlgunHijoEsMayorTiempo :: O(1)
    private boolean prioridadDeAlgunHijoEsMayorTiempo(int position) {
        boolean res = false;
        if (tieneHijoDerecho(position)){
            Traslado valueRightChild = heapPorTiempo.get(calcularPosicionHijoDerecho(position));
            Traslado valuePosition = heapPorTiempo.get(position);
            if (comparadorPorTiempo.compare(valueRightChild, valuePosition) > 0) {
                res = true;
            }
        }
        if (tieneHijoIzquierdo(position)) {
            Traslado valueLeftChild = heapPorTiempo.get(calcularPosicionHijoIzquierdo(position));
            Traslado valuePosition = heapPorTiempo.get(position);
            if (comparadorPorTiempo.compare(valueLeftChild, valuePosition) > 0) {
                res = true;
            }
        }
        return res;
    }


    // Complejidad esHoja :: O(1)
    private boolean esHoja(int indice) {
        return indice * 2 + 1 >= this.length();
    }


    // Complejidad tieneHijoIzquierdo :: O(1)
    private boolean tieneHijoIzquierdo(int indice) {
        return indice >= 0 && indice * 2 + 1 < this.length();
    }


    // Complejidad tieneHijoDerecho :: O(1)
    private boolean tieneHijoDerecho(int indice) {
        return indice >= 0 && indice * 2 + 2 < this.length(); 
    }


    // Metodos estáticos ---------------------------------------------------------------------------------------------

    // Complejidad calcularPosicionPadre :: O(1)
    private static int calcularPosicionPadre(int position) {
        int positionParent;
        if (position % 2 == 0) { 
            positionParent = (position - 2) / 2; 
        } else {
            positionParent = (position - 1) / 2; 
        }
       
        return positionParent; 
    } 


    // Complejidad calcularPosicionHijoIzquierdo :: O(1)
    private static int calcularPosicionHijoIzquierdo(int position) {
        return position * 2 + 1; 
    }


    // Complejidad calcularPosicionHijoDerecho :: O(1)
    private static int calcularPosicionHijoDerecho(int position) {
        return position * 2 + 2;  
    }


}
