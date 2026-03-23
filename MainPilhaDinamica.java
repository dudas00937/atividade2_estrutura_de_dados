public class MainPilhaDinamica {
    public static void main(String[] args) {
        System.out.println("Teste Pilha Dinâmica");
        PilhaDinamica p = new PilhaDinamica();

        p.empilhar(3);
        p.empilhar(9);
        p.empilhar(2007);
        p.verTopo();
        p.exibir();
        p.desempilhar();
        p.exibir();
        p.esvaziar();
        p.estaVazia();
    }
}