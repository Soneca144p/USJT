import java.util.*;
public class Main{
   
    public static boolean rodando = true;
    static Scanner sc = new Scanner(System.in);
   
    public static void main(String[] args){

        while(rodando == true){
            painelInicial();
            int acao = sc.nextInt();
           
            switch(acao){
                case 0:
                    rodando = false;
                    break;
                case 1:
                    Voo.exibirPainelVoos();
                    break;
                case 2:
                    gerenciarVoos();
                    break;
                default:
                    System.out.print("Erro: Ação inexistente");
                    System.out.printf("\n\nPressione ENTER para tentar novamente ---");
                    sc.nextLine();
                    sc.nextLine();
                    painelInicial();
                    break;
            }
        }

        sc.close();
    }

    static void painelInicial(){
        limparTerminal();
        System.out.printf("Bem vindo ao Sistema de voos\n\n");
        System.out.printf("Ações possíveis:\n1-Acessar Painel de Voos\n2-Gerenciar Voos\n0-Sair\n\n");
        System.out.printf("Qual operação deseja realizar? ");
    }

    static void painelDeVoos(){
        limparTerminal();
        Voo.exibir();
    }

    static void gerenciarVoos(){
        limparTerminal();
       
        System.out.printf("-=== Bem vindo ao Gerenciador de Voos ===-\n");
        System.out.printf("\nAções Possíveis:\n");
        System.out.printf("1- Consultar Voo\n");
        System.out.printf("2- Cadastrar Novo Voo\n");
        System.out.printf("3- Editar Voo\n");
        System.out.printf("4- Excluir Voo\n");
        System.out.printf("0- Voltar Para o Menu Inicial\n");

        System.out.printf("Qual ação deseja realizar? ");
        int opcao = sc.nextInt();

        switch(opcao){
            case 0:
                painelInicial();
                break;
            case 1:
                limparTerminal();
                Voo.exibir();
                break;
            case 2:
                limparTerminal();
                Voo.cadastrar();
                break;
            case 3:
                limparTerminal();
                Voo.editar();
                break;
            case 4:
                limparTerminal();
                Voo.excluir();
                break;
            default:
                System.out.print("Erro: Ação inexistente");
                System.out.printf("\n\nPressione ENTER para tentar novamente ---");
                sc.nextLine();
                sc.nextLine();
                
                gerenciarVoos();
                break;
        }

    }

    //METODO DE LIMPAR TERMINAL
    static void limparTerminal(){
        try{
            String sistema = System.getProperty("os.name").toLowerCase();

            if(sistema.contains("windows")){
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            }
        } catch(Exception e){
            System.out.println("Erro ao limpar o terminal");
        }
    }
}
