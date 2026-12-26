/**
 * @author Gustavo Henriques Vieira
 * @version 2.1.0
 */

import org.jetbrains.annotations.NotNull;

public class BinaryTree extends Node implements MyLists<BinaryTree> {

    private Node root;

    public BinaryTree() {
        this.root = null;
    }

    /**
     * Método que retorna o nó com maior chave da subárvore a partir de um nó fornecido
     *
     * @param node Raiz da subárvore
     * @return Node
     */
    private Node maxNode(@NotNull Node node) {
        while (node.hasNext()) {
            node = node.getNext();
        }
        return node;
    }

    /**
     * Método que retorna o nó com menor chave da subárvore a partir de um nó fornecido
     *
     * @param node Raiz da subárvore
     * @return Node
     */
    private Node minNode(@NotNull Node node) {
        while (node.hasPrevious()) {
            node = node.getPrevious();
        }
        return node;
    }

    /**
     * Método que retorna o valor da altura da subárvore a partir de um nó fornecido
     *
     * @param node Raiz da subárvore
     * @return int
     */
    public int height(Node node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.getPrevious()), height(node.getNext()));
    }

    /**
     * Classe para guardar um nó e sua direção segundo aplicações
     */
    private record ParentDirection(Node parent, boolean isLeftChild) {
    }

    /**
     * Método que procura pelo pai e a qual direção ele pertence a partir de uma chave
     *
     * @param key Valor da chave para a procura do nó
     * @return ParentDirection
     */
    private ParentDirection findFatherAndDirection(double key) {
        Node father = null;
        Node child = root;
        boolean isLeftChild = false;
        while (child != null) {
            if (child.getKey() == key) {
                return new ParentDirection(father, isLeftChild);
            }
            father = child;
            if (child.getKey() < key) {
                child = child.getNext();
                isLeftChild = false;
            } else {
                child = child.getPrevious();
                isLeftChild = true;
            }
        }
        return null;
    }

    /**
     * Método que verifica se a árvore binária de busca está vazia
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
    private @NotNull BinaryTree createNode(double key) {
        BinaryTree response = new BinaryTree();
        response.setKey(key);
        return response;
    }

    /**
     * Método que cria um novo nó e o acrescenta à árvore, mantendo as propriedades de uma árvore binária de busca
     *
     * @param key Chave da inserção
     * @return boolean
     */
    @Override
    public boolean addNode(double key) {
        if (this.isEmpty()) {
            this.setKey(key);
            root = this;
            return true;
        } else {
            Node aux = this;
            Node newNode = createNode(key);
            while (true) {
                if (key < aux.getKey()) {
                    if (aux.getPrevious() == null) {
                        newNode.setKey(key);
                        aux.setPrevious(newNode);
                        return true;
                    } else {
                        aux = aux.getPrevious();
                    }
                } else {
                    if (aux.getNext() == null) {
                        aux.setNext(newNode);
                        return true;
                    } else {
                        aux = aux.getNext();
                    }
                }
            }
        }
    }

    /**
     * Método que remove um nó da árvore, mantendo as propriedades de uma árvore binária de busca
     *
     * @param key Chave para a exclusão
     * @return boolean
     */
    @Override
    public boolean removeNode(double key) {
        if (this.isEmpty()) {
            return false;
        }

        Node aux = findNode(key);
        if (aux == null) {
            return false;
        }

        ParentDirection parentDirection = findFatherAndDirection(key);
        Node father = parentDirection != null ? parentDirection.parent() : null;
        boolean isLeftChild = parentDirection != null && parentDirection.isLeftChild();

        // Case 1: leaf node
        if (!aux.hasPrevious() && !aux.hasNext()) {
            if (aux == root) {
                root = null;
                return true;
            } else if (isLeftChild) {
                father.setPrevious(null);
                return true;
            } else {
                assert father != null;
                father.setNext(null);
                return true;
            }
        }

        // Case 2: only one child
        else if (aux.hasPrevious() && !aux.hasNext()) {
            if (aux == root) {
                root = aux.getNext();
                return true;
            } else if (isLeftChild) {
                father.setPrevious(aux.getNext());
                return true;
            } else {
                assert father != null;
                father.setNext(aux.getNext());
                return true;
            }
        } else if (!aux.hasPrevious() && aux.hasNext()) {
            if (aux == root) {
                root = aux.getPrevious();
                return true;
            } else if (isLeftChild) {
                father.setPrevious(aux.getPrevious());
                return true;
            } else {
                assert father != null;
                father.setNext(aux.getNext());
                return true;
            }
        }

        // Case 3: have both children
        else {
            Node child = minNode(aux.getNext());
            double childKey = child.getKey();
            removeNode(childKey);
            aux.setKey(childKey);
            return true;
        }
    }

    /**
     * Método que modifica um nó existente da árvore, dada a chave passada como parâmetro e
     * muda seu valor para uma nova chave
     *
     * @param oldKey Valor da chave antiga
     * @param newKey Valor da chave nova
     * @return boolean
     */
    @Override
    public boolean modifyNode(double oldKey, double newKey) {
        //   Node aux = findNode(oldKey); Caso queira aproveitar algo como registro, etc
        return removeNode(oldKey) && addNode(newKey);
    }

    /**
     * Método que procura por um nó na árvore, dada a chave passada como parâmetro
     *
     * @param key Chave para a busca
     * @return Node
     */
    @Override
    public Node findNode(double key) {
        Node aux = root;
        while (aux != null) {
            if (aux.getKey() == key) {
                return aux;
            }
            if (aux.getKey() < key) {
                aux = aux.getNext();
            } else {
                aux = aux.getPrevious();
            }
        }
        return null;
    }

    /**
     * Método que exibe a árvore de busca binária
     */
    @Override
    public void printNodes() {
        printNodes(root);
    }

    /**
     * Método que exibe a árvore de busca binária, a partir de um nó fornecido
     *
     * @param node Raiz da subárvore
     */
    public void printNodes(Node node) {
        if (node != null) {
            printNodes(node.getPrevious());
            System.out.print(node.getKey() + " ");
            printNodes(node.getNext());
        }
    }

    /**
     * Método que exibe as informações de um nó específico, dada uma chave fornecida como parâmetro
     *
     * @param key Chave do nó que será exibido
     */
    @Override
    public void printNode(double key) {
        Node aux = findNode(key);
        if (aux == null) {
            System.out.println("No nao existe!");
            return;
        }
        System.out.printf("Chave: %.2f / Possui filho esquerdo? %b / Possui filho direito? %b%n", aux.getKey(), aux.hasPrevious(), aux.hasNext());
    }

    /**
     * Método que verifica se um nó com uma chave presente na árvore existe
     *
     * @param key Chave do nó que será procurado
     * @return boolean
     */
    @Override
    public boolean containsNode(double key) {
        Node aux = findNode(key);
        return aux != null;
    }

    /**
     * Método que anexa novos nós para a sublista dentro de um intervalo específico
     *
     * @param node      Nó iterador de cada função
     * @param response  Nó raiz que será retornado
     * @param fromIndex Chave em que a sublista começará
     * @param toIndex   Chave em que a sublista acabará (inclui até toIndex - 1)
     */
    private void generateBinaryTree(Node node, BinaryTree response, double fromIndex, double toIndex) {
        if (node.hasPrevious()) {
            generateBinaryTree(node.getPrevious(), response, fromIndex, toIndex);
        }
        if (node.getKey() >= fromIndex && node.getKey() < toIndex) {
            response.addNode(node.getKey());
        } else {
            return;
        }
        if (node.hasNext()) {
            generateBinaryTree(node.getNext(), response, fromIndex, toIndex);
        }
    }

    /**
     * Método que retorna uma nova árvore de busca binária a partir de uma sublista dentro de um intervalo específico
     *
     * @param fromIndex Valor em que começa a lista
     * @param toIndex   Valor em que a lista acaba (toIndex - 1)
     * @return BinaryTree
     */
    public BinaryTree subList(double fromIndex, double toIndex) {
        BinaryTree response = new BinaryTree();
        generateBinaryTree(root, response, fromIndex, toIndex);
        return response;
    }

    /**
     * Método que exibe a maior chave a partir de uma árvore binária de busca
     *
     * @param binaryTree Tipo da lista utilizada
     * @return double
     */
    @Override
    public double findMax(BinaryTree binaryTree) {
        if (binaryTree.isEmpty()) {
            return Integer.MAX_VALUE;
        } else {
            Node aux = binaryTree;
            while (aux.hasNext()) {
                aux = aux.getNext();
            }
            return aux.getKey();
        }
    }

    /**
     * Método que exibe a menor chave a partir de uma árvore binária de busca
     *
     * @param binaryTree Tipo da lista utilizada
     * @return double
     */
    @Override
    public double findMin(BinaryTree binaryTree) {
        if (binaryTree.isEmpty()) {
            return Integer.MIN_VALUE;
        } else {
            Node aux = binaryTree;
            while (aux.hasPrevious()) {
                aux = aux.getPrevious();
            }
            return aux.getKey();
        }
    }

}
