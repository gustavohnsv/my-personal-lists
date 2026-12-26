/**
 * @author Gustavo Henriques Vieira
 * @version 2.1.0
 */

public interface MyMatrices<T extends NodeXY> {
    /**
     * Método que verifica se uma matriz está vazia
     *
     * @return boolean
     */
    boolean isEmpty();

    /**
     * Método que adiciona um novo nó na matriz
     *
     * @param key Chave do nó que será inserido
     * @param x   Coordenada X do nó que será inserido
     * @param y   Coordenada Y do nó que será inserido
     * @return boolean
     */
    boolean setCoordinatedNode(double key, int x, int y);

    /**
     * Método que remove um nó existente da matriz
     *
     * @param key Chave do nó que será deletado
     */
    boolean removeNode(double key);

    /**
     * Método que edita um nó existente da matriz
     *
     * @param oldKey Antiga chave do nó
     * @param newKey Nova chave do nó
     */
    boolean modifyNode(double oldKey, double newKey);

    /**
     * Método que procura por um nó na matriz, dada a chave passada como parâmetro
     *
     * @param key Chave do nó que será procurado
     * @return T
     */
    NodeXY findNode(double key);

    /**
     * Método que exibe todos os nós da matriz
     */
    void printNodes();

    /**
     * Método que exibe as informações de um nó da matriz
     *
     * @param key Chave do nó que será exibido
     */
    void printNode(double key);

    /**
     * Método que verifica se existe um nó com uma chave passada como parâmetro
     *
     * @param key Chave do nó que será procurado
     * @return boolean
     */
    boolean containsNode(double key);

    /**
     * Método que cria uma sublista a partir de quatro índices com intervalos [(x, y), (x, y))
     *
     * @param fromX Valor em que começa a lista
     * @param toX   Valor em que a lista acaba (toIndex - 1)
     * @param fromY Valor em que começa a lista
     * @param toY   Valor em que a lista acaba (toIndex - 1)
     * @return NodeXY
     */
    NodeXY subList(int fromX, int toX, int fromY, int toY);

    /**
     * Método que retorna o valor da maior chave da matriz
     *
     * @param t Tipo da lista utilizada
     * @return double
     */
    double findMax(T t);

    /**
     * Método que retorna o valor da menor chave da matriz
     *
     * @param t Tipo da lista utilizada
     * @return double
     */
    double findMin(T t);
}
