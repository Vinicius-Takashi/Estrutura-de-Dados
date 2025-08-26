public class Arvore {
    Node raiz;
    int size;

    public Arvore() {
        this.raiz = null;
        this.size = 0;
    }

    public void insertRoot(Node NovoNode) {
        this.raiz = NovoNode;
        this.size++;
    }

    public void addNode(int chave, String nome) {
        Node newNode = new Node(chave, nome);
        if (raiz == null)
            this.insertRoot(newNode);
        else {
            Node NodeTrab = this.raiz;
            while (true) {
                if (chave < NodeTrab.valor) {
                    if (NodeTrab.left == null) {
                        NodeTrab.left = newNode;
                        newNode.pai = NodeTrab;
                        newNode.nome = nome;
                        return;
                    } else
                        NodeTrab = NodeTrab.left;
                } else {
                    if (NodeTrab.right == null) {
                        NodeTrab.right = newNode;
                        newNode.pai = NodeTrab;
                        newNode.nome = nome;
                        return;
                    } else
                        NodeTrab = NodeTrab.right;
                }
            }
        }
    }
     public void preOrder() {
        preOrderRec(this.raiz);
    }

    private void preOrderRec(Node node) {
        if (node != null) {
            System.out.println(node.valor);   // visita nó
            preOrderRec(node.left);           // esquerda
            preOrderRec(node.right);          // direita
        }
    }
    public void inOrder() {
        inOrderRec(this.raiz);
    }

    private void inOrderRec(Node node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.println(node.valor);
            inOrderRec(node.right);
        }
    }
    public void postOrder() {
        postOrderRec(this.raiz);
    }

    private void postOrderRec(Node node) {
        if (node != null) {
            postOrderRec(node.left);
            postOrderRec(node.right);
            System.out.println(node.valor);
        }
    }

    public boolean contem(int K) {
        return contemRec(this.raiz, K);
    }

    private boolean contemRec(Node node, int K) {
        if (node == null) {
            return false;
        }
        if (node.valor == K) {
            return true;
        }
        if (K < node.valor) {
            return contemRec(node.left, K);
        } else {
            return contemRec(node.right, K);
        }
    }

    public int menorElemento() {
        if (raiz == null) {
            throw new IllegalStateException("Árvore vazia");
        }
        Node atual = raiz;
        while (atual.left != null) {
            atual = atual.left;
        }
        return atual.valor;
    }

    public int quantidadeNos() {
        return quantidadeNosRec(this.raiz);
    }

    private int quantidadeNosRec(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + quantidadeNosRec(node.left) + quantidadeNosRec(node.right);
    }

    public double mediaValores() {
        int[] resultado = somaEConta(this.raiz);
        if (resultado[1] == 0) {
            throw new IllegalStateException("Árvore vazia");
        }
        return (double) resultado[0] / resultado[1];
    }

    private int[] somaEConta(Node node) {
        if (node == null) {
            return new int[]{0, 0};
        }
        int[] esq = somaEConta(node.left);
        int[] dir = somaEConta(node.right);
        int soma = node.valor + esq[0] + dir[0];
        int conta = 1 + esq[1] + dir[1];
        return new int[]{soma, conta};
    }

    public int altura() {
        return alturaRec(this.raiz);
    }

    private int alturaRec(Node node) {
        if (node == null) {
            return -1;
        }
        int alturaEsq = alturaRec(node.left);
        int alturaDir = alturaRec(node.right);
        return 1 + Math.max(alturaEsq, alturaDir);
    }

    public int quantidadeNulls() {
        return quantidadeNullsRec(this.raiz);
    }

    private int quantidadeNullsRec(Node node) {
        if (node == null) {
            return 1;
        }
        return quantidadeNullsRec(node.left) + quantidadeNullsRec(node.right);
    }

    public void imprimirMultiplosDeDois() {
        imprimirMultiplosDeDoisRec(this.raiz);
    }

    private void imprimirMultiplosDeDoisRec(Node node) {
        if (node != null) {
            if (node.valor % 2 == 0) {
                System.out.println(node.valor);
            }
            imprimirMultiplosDeDoisRec(node.left);
            imprimirMultiplosDeDoisRec(node.right);
        }
    }

    public int somaElementos() {
        return somaElementosRec(this.raiz);
    }

    private int somaElementosRec(Node node) {
        if (node == null) {
            return 0;
        }
        return node.valor + somaElementosRec(node.left) + somaElementosRec(node.right);
    }
}
