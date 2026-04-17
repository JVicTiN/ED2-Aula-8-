class Arvore {
    Node raiz;

    public Arvore() {
        raiz = null;
    }

    public Node inserir(Node raiz, int valor) {
        if (raiz == null) {
            return new Node(valor);
        }

        if (valor < raiz.valor) {
            raiz.esquerda = inserir(raiz.esquerda, valor);
        } else {
            raiz.direita = inserir(raiz.direita, valor);
        }

        return raiz;
    }

        public void preOrdem(Node raiz) {
        if (raiz != null) {
            System.out.print(raiz.valor + " ");
            preOrdem(raiz.esquerda);
            preOrdem(raiz.direita);
        }
    }

        public void inOrdem(Node raiz) {
        if (raiz != null) {
            inOrdem(raiz.esquerda);
            System.out.print(raiz.valor + " ");
            inOrdem(raiz.direita);
        }
    }

        public void posOrdem(Node raiz) {
        if (raiz != null) {
            posOrdem(raiz.esquerda);
            posOrdem(raiz.direita);
            System.out.print(raiz.valor + " ");
        }
    }

        public void emNivel() {
        if (raiz == null) return;

        java.util.Queue<Node> fila = new java.util.LinkedList<>();
        fila.add(raiz);

        while (!fila.isEmpty()) {
            Node atual = fila.poll();
            System.out.print(atual.valor + " ");

            if (atual.esquerda != null) fila.add(atual.esquerda);
            if (atual.direita != null) fila.add(atual.direita);
        }
    }

        public Node remover(Node raiz, int valor) {
        if (raiz == null) return null;

        if (valor < raiz.valor) {
            raiz.esquerda = remover(raiz.esquerda, valor);
        } else if (valor > raiz.valor) {
            raiz.direita = remover(raiz.direita, valor);
        } else {

            if (raiz.esquerda == null && raiz.direita == null) {
                return null;
            }

            if (raiz.esquerda == null) return raiz.direita;
            if (raiz.direita == null) return raiz.esquerda;

            Node menor = encontrarMenor(raiz.direita);
            raiz.valor = menor.valor;
            raiz.direita = remover(raiz.direita, menor.valor);
        }

        return raiz;
    }

    private Node encontrarMenor(Node raiz) {
        while (raiz.esquerda != null) {
            raiz = raiz.esquerda;
        }
        return raiz;
    }
}