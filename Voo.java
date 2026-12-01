import java.util.*;
public class Voo {
   
     int codigo;
     String agencia, destino, horarioEmbarque, horarioSaida, status;
     static Scanner sc = new Scanner(System.in);
     static Voo[] voos = new Voo[50];
     static int quantidadeVoos = 0;
   
    //METODO DE BUSCA DE VOOS
    public static int buscarVoo(int codigoBusca) {
        for (int i = 0; i < voos.length; i++) {
            if (voos[i] != null && voos[i].codigo == codigoBusca) {
                return i; // Retorna o índice do voo encontrado
            }
        }
        return -1; // Retorna -1 se o voo não for encontrado
    }

    //METODO DE CADASTRO DOS VOOS
    public static void cadastrar(){
        if (quantidadeVoos >= voos.length) {
            System.out.println("Limite de voos atingido.");
            Main.gerenciarVoos();
            return;
        }

        Voo novoVoo = new Voo();
        String revisao;

        do {
            Main.limparTerminal();
            System.out.printf("-= CADASTRAR VOO =-\n");


            System.out.print("Digite o codigo do Voo: ");


                while (!sc.hasNextInt()) {
                    System.out.println("Digite um número válido!");
                    System.out.print("Digite o código do voo novamente: ");
                    
                    sc.nextLine();

                }
            novoVoo.codigo = sc.nextInt();
            sc.nextLine();

            // Verifica se o código do voo já existe
            while (buscarVoo(novoVoo.codigo) != -1) {
                System.out.println("Erro: Código de voo já existe. Tente novamente.");
                System.out.print("Digite o codigo do Voo: ");
                novoVoo.codigo = sc.nextInt();
                sc.nextLine();
            }

            System.out.print("Digite a agencia dele: ");
            novoVoo.agencia = sc.nextLine();

            while (novoVoo.agencia.isBlank()) {
            System.out.println("O campo não pode ficar vazio!");
            System.out.print("Digite a agência novamente: ");
            novoVoo.agencia = sc.nextLine();
            }

            System.out.print("Digite o destino dele: ");
            novoVoo.destino = sc.nextLine();

            while (novoVoo.destino.isBlank()) {
                System.out.println("O campo não pode ficar vazio!");
                System.out.print("Digite o destino novamente: ");
                novoVoo.destino = sc.nextLine();
            }

            System.out.print("Digite o Horario de Embarque(HH:MM): ");
            novoVoo.horarioEmbarque = sc.nextLine();

            while (novoVoo.horarioEmbarque.isBlank()) {
                System.out.println("O campo não pode ficar vazio!");
                System.out.print("Digite o Horário de Embarque novamente: ");
                novoVoo.horarioEmbarque = sc.nextLine();
            }

            System.out.printf("Digite o Horario de Saida(HH:MM): ");
            novoVoo.horarioSaida = sc.nextLine();
           
            //Compara se o horario de Saida é menor que o de Embarque
            while(novoVoo.horarioEmbarque.compareTo(novoVoo.horarioSaida) >= 0){
                Main.limparTerminal();
                System.out.printf("\nErro: O horario de Saida e menor que o Horario de Embarque(%s)\n", novoVoo.horarioEmbarque);
                System.out.print(" - Digite novamente o Horario de Saida(HH:MM): ");
                novoVoo.horarioSaida = sc.nextLine();

            }

            while (novoVoo.horarioSaida.isBlank()) {
                System.out.println("O campo não pode ficar vazio!");
                System.out.print("Digite o Horário de Saída novamente: ");
                novoVoo.horarioSaida = sc.nextLine();
            }

            novoVoo.status = "PREVISTO";

            //REVISAO
            Main.limparTerminal();
            System.out.println("Código: " + novoVoo.codigo);
            System.out.println("Agência: " + novoVoo.agencia);
            System.out.println("Destino: " + novoVoo.destino);
            System.out.println("Embarque: " + novoVoo.horarioEmbarque);
            System.out.println("Saída: " + novoVoo.horarioSaida);
            System.out.println("Status: " + novoVoo.status);

            System.out.printf("\n-= Informacaos estao corretas? =-");
            System.out.printf("\n-= S / N =-");

            revisao = sc.nextLine();

        }

        while (revisao.equalsIgnoreCase("N"));
            voos[quantidadeVoos] = novoVoo;
            quantidadeVoos++;

            System.out.printf("\n-= Voo Cadastrado com sucesso =-");
            System.out.printf("\n\nPressione ENTER para continuar ---");
            sc.nextLine();

            Main.gerenciarVoos();
    }
   
    //METODO DE EDIÇÃO
    public static void editar(){
        //Encontrar o voo pelo código.
        System.out.printf("-= Digite o código do voo que deseja alterar =-\n\n");
        int codigoBusca = sc.nextInt();

        int posicaoVoo = buscarVoo(codigoBusca);

        if (posicaoVoo != -1) {
            System.out.printf("-= VOO ENCONTRADO =-\n");

            if(voos[posicaoVoo].status.equals("DECOLOU")) {
                System.out.println("Voo ja decolou e nao pode mais ser alterado, por gentileza tente outro voo.");
                System.out.printf("\n\nPressione ENTER para continuar ---");
                sc.nextLine();
                sc.nextLine();

                Main.gerenciarVoos();
            }
            else{            

                System.out.printf("-=== ESCOLHA A OPCAO QUE DESEJA EDITAR DO VOO ===-\n");
                System.out.printf("1- AGENCIA\n");
                System.out.printf("2- DESTINO\n");
                System.out.printf("3- HORARIO DE EMBARQUE\n");
                System.out.printf("4- HORARIO DE SAIDA\n");
                System.out.printf("5- STATUS\n");
                System.out.printf("0- CANCELAR\n");


                int opcaoEditar = sc.nextInt();
                sc.nextLine();


                switch (opcaoEditar) {
                    //ALTERACAO DE AGENCIA
                    case 1:
                        System.out.printf("Agencia atual: %s\n", voos[posicaoVoo].agencia);
                        System.out.printf("Digite a nova agencia: ");
                        voos[posicaoVoo].agencia = sc.nextLine();
                    break;
                    //ALTERACAO DE DESTINO
                    case 2:
                        System.out.printf("Destino atual: %s\n", voos[posicaoVoo].destino);
                        System.out.printf("Digite o novo destino: ");
                        voos[posicaoVoo].destino = sc.nextLine();
                    break;
                    //ALTERACAO DE HORARIO DE EMBARQUE
                    case 3:
                        System.out.printf("Horario de embarque atual: %s\n", voos[posicaoVoo].horarioEmbarque);
                        System.out.printf("Digite o novo horario de embarque(HH:MM): ");
                        voos[posicaoVoo].horarioEmbarque = sc.nextLine();


                        //Compara se o horario de Saida é menor que o de Embarque
                        while(voos[posicaoVoo].horarioEmbarque.compareTo(voos[posicaoVoo].horarioSaida) >= 0){
                            Main.limparTerminal();
                            System.out.printf("\nErro: O horario de Saida(%s) e Menor que o Horario de Embarque \n", voos[posicaoVoo].horarioSaida);
                            System.out.print(" - Digite novamente o Horario de Embarque(HH:MM): ");
                            voos[posicaoVoo].horarioEmbarque = sc.nextLine();

                        }
                    break;
                    //ALTERACAO DE HORARIO DE SAIDA
                    case 4:
                        System.out.printf("Horario de saida atual: %s\n", voos[posicaoVoo].horarioSaida);
                        System.out.printf("Digite o novo horario de saida(HH:MM): ");
                        voos[posicaoVoo].horarioSaida = sc.nextLine();


                        //Compara se o horario de Saida é menor que o de Embarque
                        while(voos[posicaoVoo].horarioSaida.compareTo(voos[posicaoVoo].horarioEmbarque) <= 0){
                            Main.limparTerminal();
                            System.out.printf("\nErro: O horario de Saida e menor que o Horario de Embarque(%s)\n", voos[posicaoVoo].horarioEmbarque);
                            System.out.print(" - Digite novamente o Horario de Saida(HH:MM): ");
                            voos[posicaoVoo].horarioSaida = sc.nextLine();

                        }
                    break;
                    //ALTERACAO DE STATUS
                    case 5:
                        Main.limparTerminal();
                        System.out.printf("-=== DEFINA O NOVO STATUS DO VOO ===-\n");
                        System.out.printf("\nStatus atual: %s\n\n", voos[posicaoVoo].status);
                        System.out.printf("1- CONFIRMADO\n");
                        System.out.printf("2- EMBARQUE EM CURSO\n");
                        System.out.printf("3- EMBARQUE ENCERRADO\n");
                        System.out.printf("4- DECOLOU\n");
                        System.out.printf("0- CANCELAR\n");

                        int opcaoStatus = sc.nextInt();
                        sc.nextLine();

                            switch (opcaoStatus) {
                                case 1:
                                voos[posicaoVoo].status = "CONFIRMADO";
                                System.out.printf("\n\nSTATUS ALTERADO ---");
                                System.out.printf("\n\nPressione ENTER para continuar ---");
                                sc.nextLine();
                             break;
                                case 2:
                                if (voos[posicaoVoo].status.equals("CONFIRMADO")) {
                                    voos[posicaoVoo].status = "EMBARQUE EM CURSO";
                                    System.out.printf("\n\nSTATUS ALTERADO ---");
                                    System.out.printf("\n\nPressione ENTER para continuar ---");
                                    sc.nextLine();
                                } else {
                                    System.out.println("Erro: O status só pode ser alterado para 'EMBARQUE EM CURSO' se o status atual for 'CONFIRMADO'.");
                                    System.out.printf("\n\nPressione ENTER para continuar ---");
                                    sc.nextLine();
                                }
                             break;
                                case 3:
                                if (voos[posicaoVoo].status.equals("EMBARQUE EM CURSO")) {
                                    voos[posicaoVoo].status = "EMBARQUE ENCERRADO";
                                    System.out.printf("\n\nSTATUS ALTERADO ---");
                                    System.out.printf("\n\nPressione ENTER para continuar ---");
                                    sc.nextLine();
                                } else {
                                    System.out.println("Erro: O status só pode ser alterado para 'EMBARQUE ENCERRADO' se o status atual for 'EMBARQUE EM CURSO'.");
                                    System.out.printf("\n\nPressione ENTER para continuar ---");
                                    sc.nextLine();
                                }
                           
                             break;
                                case 4:
                                if (voos[posicaoVoo].status.equals("EMBARQUE ENCERRADO")) {
                                    voos[posicaoVoo].status = "DECOLOU";
                                    System.out.printf("\n\nSTATUS ALTERADO ---");
                                    System.out.printf("\n\nPressione ENTER para continuar ---");
                                    sc.nextLine();
                                } else {
                                    System.out.println("Erro: O status só pode ser alterado para 'DECOLOU' se o status atual for 'EMBARQUE ENCERRADO'.");
                                    System.out.printf("\n\nPressione ENTER para continuar ---");
                                    sc.nextLine();
                                }
                             break;
                                case 0:
                                System.out.printf("Alteração de status cancelada.\n");  
                                System.out.printf("\n\nPressione ENTER para continuar ---");
                                sc.nextLine();
                                Main.painelInicial();
                             break;
                                default:
                                System.out.print("Erro: Ação inexistente");
                                System.out.printf("\n\nPressione ENTER para continuar ---");
                                sc.nextLine();
                                Voo.editar();
                            break;
                            }
                    break;
                    case 0:
                        System.out.printf("Alteração cancelada.\n");
                        System.out.printf("\n\nPressione ENTER para continuar ---");
                        sc.nextLine();
                        Main.painelInicial();
                        break;
                    default:
                        System.out.print("Erro: Ação inexistente");
                        System.out.printf("\n\nPressione ENTER para continuar ---");
                        sc.nextLine();
                    break; // Sai do loop após encontrar o voo correspondente
            }
            Main.gerenciarVoos();
        }
        }
        else {
            System.out.println("Voo não encontrado!");
            System.out.printf("\n\nPressione ENTER para continuar ---");
            sc.nextLine();
            sc.nextLine();
            Main.painelInicial();
        }



    }

    //METODO DE EXIBICAO
    public static void exibir() {
        System.out.printf("-= Digite o código do voo a ser exibido =-\n\n");
        int codigoBusca = sc.nextInt();
        sc.nextLine();

        int posicao = buscarVoo(codigoBusca);
            if (posicao != -1) {

             System.out.println("Código: " + voos[posicao].codigo);
             System.out.println("Agência: " + voos[posicao].agencia);
             System.out.println("Destino: " + voos[posicao].destino);
             System.out.println("Embarque: " + voos[posicao].horarioEmbarque);
             System.out.println("Saída: " + voos[posicao].horarioSaida);
             System.out.println("Status: " + voos[posicao].status);

            } else {
                System.out.println("Voo não encontrado!");
            }

        System.out.printf("\n\nPressione ENTER para continuar ---");
        sc.nextLine();
        Main.painelInicial();
    }

    //METODO DE EXIBIR PAINEL
    public static void exibirPainelVoos(){
        Main.limparTerminal();

        for(int i = 1; i <= voos.length; i++){
            int posicao = buscarVoo(i);
            if (posicao != -1) {

                System.out.printf("\n-= Voo %d =-\n\n",i);

                System.out.println("Código: " + voos[posicao].codigo);
                System.out.println("Agência: " + voos[posicao].agencia);
                System.out.println("Destino: " + voos[posicao].destino);
                System.out.println("Embarque: " + voos[posicao].horarioEmbarque);
                System.out.println("Saída: " + voos[posicao].horarioSaida);
                System.out.println("Status: " + voos[posicao].status);
            }
        }
        System.out.printf("\nPressione ENTER para voltar ao painel inicial ---");
        sc.nextLine();
    }

    //METODO DE EXCLUSÃO
    public static void excluir() {
        System.out.println("Digite o código do voo que deseja excluir:");
        int codigoBusca = sc.nextInt();
        sc.nextLine();

        int posicaoVoo = buscarVoo(codigoBusca);

        if (voos[posicaoVoo].codigo == codigoBusca) {
            System.out.printf("-= VOO ENCONTRADO =-\n");
            if(voos[posicaoVoo].status.equals("DECOLOU")) {

                if (posicaoVoo != -1) {
                    for (int i = posicaoVoo; i < quantidadeVoos - 1; i++) {
                        voos[i] = voos[i + 1];
                    }
                    voos[quantidadeVoos - 1] = null;
                    quantidadeVoos--;
                    System.out.println("Voo excluído com sucesso!");
                }
            }
            else{
                System.out.println("Voo ainda não decolou e não pode ser excluido");
                System.out.printf("\n\nPressione ENTER para continuar ---");
                sc.nextLine();
                Main.gerenciarVoos();
            }
        }
        else{
            System.out.println("Voo não encontrado!");
        }

        System.out.printf("\n\nPressione ENTER para continuar ---");
        sc.nextLine();
        Main.painelInicial();
    }
}