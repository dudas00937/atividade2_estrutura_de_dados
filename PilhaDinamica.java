public class PilhaDinamica {
    NoInteiro topo;

    public PilhaDinamica() {
        this.topo = new NoInteiro(null);
    }


    public void empilhar(int numero) {
        if (estaVazia()) {
            this.topo.setConteudo(numero);
            System.out.println("Número " + numero + " empilhado na Pilha.");
        } else {
            NoInteiro novoNo = new NoInteiro(numero);
            novoNo.setProx(this.topo);
            this.topo = novoNo;
            System.out.println("Número " + numero + " empilhado na Pilha.");
        }
    }

    public void desempilhar() {
        if (!estaVazia()) {
            System.out.println("Número " + this.topo.getConteudo() + " desempilhado.");
            if (this.topo.getProx() == null) {
                this.topo.setConteudo(null);
            } else {
                this.topo = this.topo.getProx();
            }
        }
    }

    public boolean estaVazia() {
        if (this.topo.getConteudo() == null) {
            System.out.println("A Pilha está vazia.");
            return true;
        }
        return false;
    }

    public void exibir() {
        if (!estaVazia()) {
            System.out.println("Exibindo Pilha:");
            NoInteiro aux = this.topo;
            while (aux != null) {
                System.out.println(aux.getConteudo());
                aux = aux.getProx();
            }
        }
    }

    public void verTopo() {
        if (!estaVazia()) {
            System.out.println("Elemento no topo: " + this.topo.getConteudo());
        }
    }

    public void esvaziar() {
        if (!estaVazia()) {
            this.topo = new NoInteiro(null);
            System.out.println("A Pilha foi esvaziada.");
        }
    }
}