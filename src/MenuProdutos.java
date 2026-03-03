import java.util.ArrayList;
import java.util.Scanner;

public class MenuProdutos {
    
    ArrayList<Produto> produtos = new ArrayList<>();

    public int exibeopcoes(){
        int opcoes = 1;

        Scanner s = new Scanner(System.in);

        System.out.println("1) Cadastrar Produto");
        System.out.println("2) Remover Produto");
        System.out.println("3) Listar Produto");
        System.out.println("4) Exibir informações de um Produto");
        System.out.println();
        System.out.println("ou digite 0 (zero) para sair.");
        System.out.println("Qual opção desejada? ");


        if(s.hasNextInt())
        {
            opcao = s.nextInt();
            this.executaAcao(opcao);
        }else{
            System.out.println("Opcao Escolhida invalida")
        }

        return(opcao);
    }

    public void cadastrar(){
        
    }
}
