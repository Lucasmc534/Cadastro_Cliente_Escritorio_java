import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        //variáveis para armazenar os dados do cliente
        String motivoContato = "não definido";
        String dataConsulta = "sem agendamento";
        int menuOption = 0; // Variável para armazenar a opção do menu escolhida pelo usuário

        //apresentação do sistema
        System.out.print("olá, seja bem vindo, ao escrtório de advocacia Zafani" + "\n" + "Por gentileza, digite seu nome:");
        String name = scanner.nextLine();
        System.out.println("Olá, " + name + "!\n");

        //sistema de cadastro de cliente
        System.out.println("Gostari de se cadrar-se como cliente? (s/n)");
        String resposta = scanner.nextLine();

        if (resposta.equalsIgnoreCase("s")) {

            //email e telefone
            System.out.println("Por favor, digite seu email:");
            String email = scanner.nextLine();
            System.out.println("email Registrado: " + email + "\n");

            System.out.println("Por favor, digite seu telefone:");
            String telefone = scanner.nextLine();
            System.out.println("Telefone registrado: " + telefone + "\n");

            //criação do objeto cliente com os dados fornecidos - usando o construtor da classe Cliente
            Cliente cliente = new Cliente(name, email, telefone);

            //motivo do contato
            System.out.println("Qual é o motivo do seu contato?" + "\n" + 
            "1. Consultoria jurídica" + "\n" + 
            "2. Representação legal" + "\n" + 
            "3. Resolução de disputas" + "\n" + 
            "4. Outros");

            if (scanner.hasNextInt()) {
                int motivo = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer do scanner

                motivoContato = switch (motivo) {
                    case 1 -> "Consultoria jurídica";
                    case 2 -> "Representação legal";
                    case 3 -> "Resolução de disputas";
                    case 4 -> "Outros";
                    default -> "Motivo desconhecido";
                };
                //usando o setter para atualizar o motivo de contato do cliente
                cliente.setMotivoContato(motivoContato);
                System.out.println("Motivo do contato registrado: " + motivoContato + "\n");

            } else {
                System.out.println("Entrada inválida. Por favor, digite um número válido.");
                return; // Encerrar o programa devido à entrada inválida
            }
            //agendamento de consulta
            System.out.println("Já gostaria de agendar uma consulta? (s/n)");
            String respostaConsulta = scanner.nextLine();

            if (respostaConsulta.equalsIgnoreCase("s")) {

                System.out.println("Por favor, digite a data desejada para a consulta (dd/mm/yyyy):");
                dataConsulta = scanner.nextLine();

                //usando o setter para atualizar a data da consulta do cliente
                cliente.setDataConsulta(dataConsulta);
                System.out.println("Consulta agendada para " + dataConsulta + ".");
            } else {
                System.out.println("Tudo bem! Se precisar de algo, estamos aqui para ajudar, confira nosso menu de opções:\n");
            }
            //mensagem de confirmação de cadastro
            System.out.println("\n================Resumo do cadastro================");
            System.out.println("nome: " + cliente.getNome());
            System.out.println("email: " + cliente.getEmail());
            System.out.println("telefone: " + cliente.getTelefone());
            System.out.println("motivo do contato: " + cliente.getMotivoContato());
            System.out.println("data da consulta: " + cliente.getDataConsulta());

            System.out.println("Cadastro realizado com sucesso!\n" + "Agradecemos por escolher o escritório de advocacia Zafani, " + name + ".\n");

        } else {
            System.out.println("\nTudo bem! Se precisar de algo, estamos aqui para ajudar, confira nosso menu de opções:\n");
        }
        //menu de opções para o cliente
        do {
            System.out.println("\n======Menu de opções======");
            System.out.println("1. cadrar-se como cliente");
            System.out.println("2. Status como cliente");
            System.out.println("3. Agendar consulta");
            System.out.println("4. Cancelar consulta");
            System.out.println("5. Atualizar motivo de contato");
            System.out.println("6. Sair");
            System.out.print("Digite o número da opção desejada: ");

            if (scanner.hasNextInt()) {
                menuOption = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer do scanner

                switch (menuOption) {
            case 1 -> System.out.println("Opção 1 selecionada: Cadastrar-se como cliente");
            case 2 -> System.out.println("Opção 2 selecionada: Status como cliente");
            case 3 -> System.out.println("Opção 3 selecionada: Agendar consulta");
            case 4 -> System.out.println("Opção 4 selecionada: Cancelar consulta");
            case 5 -> System.out.println("Opção 5 selecionada: Atualizar motivo de contato");
            case 6 -> System.out.println("\nSaindo do sistema... \nObrigado por usar nossos serviços!\n");
            default -> System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
        }

            } else {
                System.out.println("Entrada inválida. Por favor, digite um número válido.");
                scanner.nextLine(); // Limpar o buffer do scanner
            }

        } while (menuOption != 6); // Loop infinito para manter o menu ativo até que o usuário escolha sair

    scanner.close(); // Fechar o scanner para evitar vazamento de recursos
    }
}