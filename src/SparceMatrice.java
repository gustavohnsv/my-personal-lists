/**
 * @author Gustavo Henriques Vieira
 * @version 2.1.0
 */

import org.jetbrains.annotations.NotNull;

public class SparceMatrice extends NodeXY implements MyMatrices<SparceMatrice> {

    private NodeXY root;

    /**
     * Método que verifica se a matriz está vazia
     *
     * @return boolean
     */
    @Override
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Método que cria um novo nó com o valor passado como chave
     *
     * @param key Valor passado como chave
     * @return Node
     */
    private @NotNull NodeXY createNode(double key) {
        NodeXY response = new NodeXY();
        response.setKey(key);
        return response;
    }

    /**
     * Método que cria um novo nó e o acrescenta à matriz, conforme as coordenadas
     *
     * @param key Chave do nó que será inserido
     * @param x   Coordenada X do nó que será inserido
     * @param y   Coordenada Y do nó que será inserido
     * @return boolean
     */
    @Override
    public boolean setCoordinatedNode(double key, int x, int y) {
        NodeXY newNode = createNode(key);
        newNode.setCoordinateX(x);
        newNode.setCoordinateY(y);
        if (this.isEmpty()) {
            root = newNode;
            return true;
        }
        NodeXY aux = root;
        NodeXY previous = null;
        while (aux != null && (aux.getCoordinateX() < x || (aux.getCoordinateX() == x && aux.getCoordinateY() < y))) {
            previous = aux;
            aux = aux.getNext();
        }
        if (previous == null) {
            newNode.setNext(root);
            root = newNode;
        } else {
            newNode.setNext(aux);
            previous.setNext(newNode);
        }
        return true;
    }

    /**
     * Método que remove um nó da matriz pela chave
     *
     * @param key Chave para a exclusão
     * @return boolean
     */
    @Override
    public boolean removeNode(double key) {
        if (this.isEmpty()) {
            return false;
        }
        NodeXY aux = root;
        NodeXY previous = null;
        while (aux != null && aux.getKey() != key) {
            previous = aux;
            aux = aux.getNext();
        }
        if (aux == null) {
            return false;
        }
        if (aux == root) {
            root = aux.getNext();
        } else {
            previous.setNext(aux.getNext());
        }

        aux.setNext(null);
        aux.setCoordinateX(Integer.MIN_VALUE);
        aux.setCoordinateY(Integer.MIN_VALUE);

        return true;
    }

    /**
     * Método que modifica um nó existente da matriz, dada a chave passada como parâmetro e
     * muda seu valor para uma nova chave
     *
     * @param oldKey Valor da chave antiga
     * @param newKey Valor da chave nova
     * @return boolean
     */
    @Override
    public boolean modifyNode(double oldKey, double newKey) {
        //   NodeXY aux = findNode(oldKey); Caso queira aproveitar algo como registro, etc
        NodeXY aux = findNode(oldKey);
        return removeNode(oldKey) && setCoordinatedNode(newKey, aux.getCoordinateX(), aux.getCoordinateY());
    }

    /**
     * Método que procura por um nó na matriz, dada a chave passada como parâmetro
     *
     * @param key Chave para a busca
     * @return Node
     */
    @Override
    public NodeXY findNode(double key) {
        NodeXY aux = root;
        while (aux != null) {
            if (aux.getKey() == key) {
                return aux;
            }
            aux = aux.getNext();
        }
        return null;
    }

    /**
     * Método que exibe a matriz
     */
    @Override
    public void printNodes() {
        NodeXY aux = root;
        while (aux != null) {
            System.out.print(aux.getKey() + " ");
            aux = aux.getNext();
        }
    }

    /**
     * Método que exibe as informações de um nó específico, dada uma chave fornecida como parâmetro
     *
     * @param key Chave do nó que será exibido
     */
    @Override
    public void printNode(double key) {
        NodeXY aux = findNode(key);
        if (aux == null) {
            System.out.println("No nao existe!");
            return;
        }
        System.out.printf("Chave: %.2f / Coordenada X: %d / Coordenada Y: %d / Possui proximo? %b%n",
                aux.getKey(), aux.getCoordinateX(), aux.getCoordinateY(), aux.hasNext());
    }

    /**
     * Método que verifica se um nó com uma chave presente na matriz existe
     *
     * @param key Chave do nó que será procurado
     * @return boolean
     */
    @Override
    public boolean containsNode(double key) {
        NodeXY aux = findNode(key);
        return aux != null;
    }

    /**
     * Método que anexa novos nós para a sublista dentro de um intervalo específico
     *
     * @param node         Nó iterador de cada função
     * @param response     Nó raiz que será retornado
     * @param coordinatesX Arranjo de posições limitantes [x, X]
     * @param coordinatesY Arranjo de posições limitantes [y, Y]
     */
    private void generateSublist(NodeXY node, SparceMatrice response, int[] coordinatesX, int[] coordinatesY) {
        while (node != null) {
            if (node.getCoordinateX() >= coordinatesX[0] && node.getCoordinateY() >= coordinatesY[0] &&
                    node.getCoordinateX() < coordinatesX[1] && node.getCoordinateY() < coordinatesY[1]) {
                response.setCoordinatedNode(node.getKey(), node.getCoordinateX(), node.getCoordinateY());
            }
            node = node.getNext();
        }
    }

    /**
     * Método que retorna uma nova matriz a partir de uma sublista dentro de um intervalo
     * específico
     *
     * @param fromX Valor em que começa a lista
     * @param toX   Valor em que a lista acaba (toIndex - 1)
     * @param fromY Valor em que começa a lista
     * @param toY   Valor em que a lista acaba (toIndex - 1)
     * @return SparceMatrice
     */
    @Override
    public SparceMatrice subList(int fromX, int toX, int fromY, int toY) {
        SparceMatrice response = new SparceMatrice();
        int[] coordinatesX = {fromX, toX};
        int[] coordinatesY = {fromY, toY};
        generateSublist(root, response, coordinatesX, coordinatesY);
        return response;
    }

    /**
     * Método que exibe a maior chave a partir de uma matriz
     *
     * @param sparceMatrice Tipo da lista utilizada
     * @return double
     */
    @Override
    public double findMax(SparceMatrice sparceMatrice) {
        if (sparceMatrice.isEmpty()) {
            return Integer.MIN_VALUE;
        } else {
            NodeXY aux = sparceMatrice.root;
            double response = Integer.MIN_VALUE;
            while (aux != null) {
                if (aux.getKey() > response) {
                    response = aux.getKey();
                }
                aux = aux.getNext();
            }
            return response;
        }
    }

    /**
     * Método que exibe a menor chave a partir de uma matriz
     *
     * @param sparceMatrice Tipo da lista utilizada
     * @return double
     */
    @Override
    public double findMin(SparceMatrice sparceMatrice) {
        if (sparceMatrice.isEmpty()) {
            return Integer.MAX_VALUE;
        } else {
            NodeXY aux = sparceMatrice.root;
            double response = Integer.MAX_VALUE;
            while (aux != null) {
                if (aux.getKey() < response) {
                    response = aux.getKey();
                }
                aux = aux.getNext();
            }
            return response;
        }
    }

}
