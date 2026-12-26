/**
 * @author Gustavo Henriques Vieira
 * @version 2.1.0
 */

public class NodeXY {

    private double key;
    private int coordinateX;
    private int coordinateY;
    private NodeXY next;
    private NodeXY previous;

    /**
     * Método para definir um valor para a chave
     *
     * @param key Valor para ser definido como chave
     */
    public void setKey(double key) {
        this.key = key;
    }

    /**
     * Método para definir a posição do nó com base na coordenada X
     *
     * @param coordinateX Valor para ser definido como posição X
     */
    public void setCoordinateX(int coordinateX) {
        this.coordinateX = coordinateX;
    }

    /**
     * Método para definir a posição do nó com base na coordenada Y
     *
     * @param coordinateY Valor para ser definido como posição Y
     */
    public void setCoordinateY(int coordinateY) {
        this.coordinateY = coordinateY;
    }

    /**
     * Método para definir um nó sucessor ao atual
     *
     * @param next Nó para ser definido como sucessor do nó atual
     */
    public void setNext(NodeXY next) {
        this.next = next;
    }

    /**
     * Método para definir um nó anterior ao atual
     *
     * @param previous Nó para ser definido como anterior do nó atual
     */
    public void setPrevious(NodeXY previous) {
        this.previous = previous;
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
     * Método para obter o valor da coordenada X do nó
     *
     * @return int
     */
    public int getCoordinateX() {
        return coordinateX;
    }

    /**
     * Método para obter o valor da coordenada Y do nó
     *
     * @return int
     */
    public int getCoordinateY() {
        return coordinateY;
    }

    /**
     * Método para obter o nó sucessor
     *
     * @return Node
     */
    public NodeXY getNext() {
        return next;
    }

    /**
     * Método para obter o nó anterior
     *
     * @return Node
     */
    public NodeXY getPrevious() {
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
