import java.util.ArrayList;
import java.util.Scanner;
public class Principal{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        ArrayList<Pessoa> ListaP = new ArrayList<Pessoa>();
        Pessoa obj1 = new Pessoa();
        Pessoa obj2 = new Pessoa("Rafael", 35);
        Pessoa obj3 = new Pessoa();
        Pessoa obj4 = new Pessoa("Gabriel",29, new Endereco("a",1,"b"));
        

       System.out.println("digite o nome: ");
       obj3.setNome(input.nextLine());
       System.out.println("digite a Idade: ");
       obj3.setIdade(input.nextInt());
       //System.out.println("digite o enderoco: ");

/*


        System.out.println(obj1.toString());
        System.out.println(obj2.toString());
        System.out.println(obj3.toString());
        System.out.println(obj4.toString());
*/
        ListaP.add(obj1);
        ListaP.add(obj2);
        ListaP.add(obj3);
        ListaP.add(obj4);
       
        
        for(Pessoa auxP : ListaP){
            System.out.println(auxP.toString());
        }
        
        ListaP.get(0).setNome("Joaquim");
        ListaP.get(0).setIdade(1);
        //System.out.println(ListaP.get(0).toString());
        //System.out.println(obj1.toString());
        

        input.close();
    }
}