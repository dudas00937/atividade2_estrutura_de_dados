public class MainPilhaSimples {
    public static void main(String[] args) {
        System.out.println("Teste Pilha Simples");
        PilhaSimples p = new PilhaSimples(3);

        p.empilhar(7);
        p.empilhar(6);
        p.empilhar(2007);
        p.verTopo();
        p.exibirPilha();
        p.desempilhar();
        p.exibirPilha();
        p.esvaziar();
        p.estaVazia();
    }
}