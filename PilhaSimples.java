public class PilhaSimples {
    Integer[] pilha;
    int topo;

    public PilhaSimples(int tamanho) {
        this.pilha = new Integer[tamanho];
        this.topo = -1; 
    }

    public void empilhar(int numero) {
        if (!estaCheia()) {
            this.topo++;
            this.pilha[this.topo] = numero;
            System.out.println("O número " + numero + " foi empilhado com sucesso.");
        }
    }

    public void desempilhar() {
        if (!estaVazia()) {
            System.out.println("O número " + this.pilha[this.topo] + " foi desempilhado.");
            this.pilha[this.topo] = null;
            this.topo--;
        }
    }

    public boolean estaCheia() {
        if (this.topo == this.pilha.length - 1) {
            System.out.println("A pilha está cheia!");
            return true;
        }
        return false;
    }

    public boolean estaVazia() {
        if (this.topo == -1) {
            System.out.println("A pilha está vazia!");
            return true;
        }
        return false;
    }

    public void exibirPilha() {
        if (!estaVazia()) {
            System.out.println("Exibindo Pilha:");
            for (int i = this.topo; i >= 0; i--) {
                System.out.println(this.pilha[i]);
            }
        }
    }

    public void esvaziar() {
        if (!estaVazia()) {
            while (this.topo != -1) {
                this.pilha[this.topo] = null;
                this.topo--;
            }
            System.out.println("A pilha foi esvaziada.");
        }
    }

    public void verTopo() {
        if (!estaVazia()) {
            System.out.println("Elemento no topo: " + this.pilha[this.topo]);
        }
    }
}