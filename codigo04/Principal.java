public class Principal {
    public static void main(String[] args) {
        Fila<Integer> fila = new Fila<Integer>("Números Inteiros");
        fila.Enfilerar(1);
        fila.Enfilerar(2);
        fila.Enfilerar(3);
        fila.Enfilerar(4);
        fila.imprimeFila();
        /*
        fila.imprimeFila();
        System.out.println("Desenfilerando: " + fila.Desenfilerar());
        */
        Integer total = 1;
        for (int i =0 ; i <4; i++){
            total  *= fila.Desenfilerar();
        }
        System.out.println("total: " + total);
    }
}