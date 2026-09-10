public class Pilha<T> {
    private String nomePilha;
    private No<T> topo;

    public Pilha() {
        this("");
    }

    public Pilha(String nomePilha) {
        this.nomePilha = nomePilha;
        this.topo = null;
    }

    public void push(T dado) {
        No<T> novoNo = new No<>(dado);
        if (topo == null) {
            topo = novoNo;
        } else {
            novoNo.setNextNo(topo);
            topo = novoNo;
        }
    }

    public void imprimePilha() {
        No<T> noAuxiliar = topo;
        while (noAuxiliar != null) {
            System.out.println(noAuxiliar.getDado());
            noAuxiliar = noAuxiliar.getNextNo();
        }
    }

    public T pop() {
        if (topo == null) {
            System.out.println("Pilha vazia!");
            return null;
        } else {
            T dado = topo.getDado();
            topo = topo.getNextNo();
            return dado;
        }
    }

    public void setNomePilha(String nomePilha) {
        this.nomePilha = nomePilha;
    }

    public String getNomePilha() {
        return nomePilha;
    }

    public void setTopo(No<T> topo) {
        this.topo = topo;
    }

    public No<T> getTopo() {
        return topo;
    }
}