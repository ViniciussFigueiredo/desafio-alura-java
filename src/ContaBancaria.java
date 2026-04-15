import java.util.Scanner;

/*
    - Inicializar dados do cliente
    - Menu de opções
    - Visualização do saldo
    - Envio de valor
    - Recebimento de valor
 */

public class ContaBancaria {
    static void main() {
        Scanner leitura = new Scanner(System.in);
        String nome = "";
        String tipoConta = "";
        int saldo = 0;

        System.out.println("Cadastrar dados:");

        System.out.println("Informe seu nome completo:");
        nome = leitura.nextLine();

        System.out.println("Informe o tipo da sua conta:");
        tipoConta = leitura.nextLine();

        System.out.println("Informe o saldo da sua conta:");
        saldo = leitura.nextInt();

        System.out.println("""
                ================================================
                Nome: %s
                Conta: %s
                Saldo: R$ %d
                ================================================
                """.formatted(nome, tipoConta, saldo)
        );

        int opcao = 0;

        while (opcao != 4 ) {
            System.out.println("""
                    Operações
                    
                    1- Consultar Saldo
                    2- Receber Valor
                    3- Transferir Valor
                    4- Sair
                    
                    Digite a opção desejada:
                    """
            );
            opcao = leitura.nextInt();

            if (opcao == 1) {
                System.out.println("Seu saldo atual e de:" + saldo);
            } else if (opcao == 2) {
                int valorRecebido = 0;
                System.out.println("Informe o valor a ser recebido em sua conta:");
                valorRecebido = leitura.nextInt();
                saldo = saldo + valorRecebido;
                System.out.println("Valor recebido com sucesso");
            } else if (opcao == 3) {
                int valorEnviado = 0;
                System.out.println("Informe o valor que deseja transferir");
                valorEnviado = leitura.nextInt();

                if (valorEnviado <= saldo) {
                    saldo = saldo - valorEnviado;
                    System.out.println("""
                    Transacao efetuada com sucesso!"
                    Seu saldo agora e: %d
                    """.formatted(saldo)
                    );
                } else {
                    System.out.println("Saldo insuficiente");
                }
            } else if (opcao > 4) {
                System.out.println("Opção invalida!");
            }
        }

    }
}
