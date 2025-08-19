package NuestraPropiaClaseArbol;

public class NodoArbolBinario<T extends Comparable<T>> {

    private T element;
    private NodoArbolBinario<T> parent;
    private NodoArbolBinario<T> left;//izquierdo
    private NodoArbolBinario<T> right;//derecho

    public NodoArbolBinario(T element, NodoArbolBinario<T> padre, NodoArbolBinario<T> left, NodoArbolBinario<T> right) {
        this.element = element;
        this.parent = parent;
        this.left = left;
        this.right = right;
    }
    
    public NodoArbolBinario(T element) {
        this.element = element;
    }

    public NodoArbolBinario(NodoArbolBinario<T> parent) {
        this.parent = parent;
    }

    public NodoArbolBinario(NodoArbolBinario<T> left, NodoArbolBinario<T> right) {
        this.left = left;
        this.right = right;
    }

    public T getElement() {
        return element;
    }

    public void setElement(T element) {
        this.element = element;
    }

    public NodoArbolBinario<T> getParent() {
        return parent;
    }

    public void setParent(NodoArbolBinario<T> padre) {
        this.parent = padre;
    }

    public NodoArbolBinario<T> getLeft() {
        return left;
    }

    public void setLeft(NodoArbolBinario<T> left) {
        this.left = left;
    }

    public NodoArbolBinario<T> getRight() {
        return right;
    }

    public void setRight(NodoArbolBinario<T> right) {
        this.right = right;
    }
    
}
