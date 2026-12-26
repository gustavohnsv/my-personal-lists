/**
 * @author Gustavo Henriques Vieira
 * @version 2.1.0
 */

public class Node {

    private double key;
    private Node next;
    private Node previous;

    /**
     * Método para definir um valor para a chave
     *
     * @param key Valor para ser definido como chave
     */
    public void setKey(double key) {
        this.key = key;
    }

    /**
     * Método para definir um nó anterior ao atual
     *
     * @param previous Nó para ser definido como anterior do nó atual
     */
    public void setPrevious(Node previous) {
        this.previous = previous;
    }

    /**
     * Método para definir um nó sucessor ao atual
     *
     * @param next Nó para ser definido como sucessor do nó atual
     */
    public void setNext(Node next) {
        this.next = next;
    }

    /**
     * Método para obter o valor da chave do nó
     *
     * @return double
     */
    public double getKey() {
        return key;
    }

    /**
     * Método para obter o nó sucessor
     *
     * @return Node
     */
    public Node getNext() {
        return next;
    }

    /**
     * Método para obter o nó anterior
     *
     * @return Node
     */
    public Node getPrevious() {
        return previous;
    }

    /**
     * Método que verifica se o nó atual possui um nó sucessor
     *
     * @return boolean
     */
    public boolean hasNext() {
        return getNext() != null;
    }

    /**
     * Método que verifica se o nó atual possui um nó anterior
     *
     * @return boolean
     */
    public boolean hasPrevious() {
        return getPrevious() != null;
    }

}
