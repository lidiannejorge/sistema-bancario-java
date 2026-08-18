import entities.Conta;
import entities.ContaCorrente;
import entities.ContaPoupanca;
import entities.Banco;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Locale.setDefault(Locale.US);
    Scanner scanner = new Scanner(System.in);
    Banco banco = new Banco();

    String continuar = "s";

    // Repete o cadastro enquanto a resposta for "s"
    while (continuar.equalsIgnoreCase("s")) {

        System.out.println("\n--- CADASTRO DE CONTA ---");

        System.out.print("Nome do titular: ");
        String titular = scanner.nextLine();

        System.out.print("Número da conta: ");
        int numeroConta = scanner.nextInt();

        System.out.print("Saldo inicial: ");
        double saldo = scanner.nextDouble();
        scanner.nextLine(); // Limpa o Enter que ficou no teclado

        System.out.print("Tipo (n = normal / p = poupança / c = corrente): ");
        String tipo = scanner.nextLine();

        // A variável é do tipo Conta porque qualquer tipo de conta é uma Conta
        Conta conta;

        if (tipo.equalsIgnoreCase("p")) {

            System.out.print("Taxa de rendimento (ex.: 0.01 para 1%): ");
            double taxa = scanner.nextDouble();
            scanner.nextLine();

            ContaPoupanca poupanca = new ContaPoupanca(
                    saldo, numeroConta, titular, taxa
            );

            // Usa o método específico da ContaPoupanca
            poupanca.renderJuros();

            conta = poupanca;

        } else if (tipo.equalsIgnoreCase("c")) {

            System.out.print("Limite da conta corrente: ");
            double limite = scanner.nextDouble();
            scanner.nextLine();

            conta = new ContaCorrente(
                    saldo, numeroConta, titular, limite
            );

        } else {
            // Cria uma conta normal
            conta = new Conta(saldo, numeroConta, titular);
        }

        // Adiciona o objeto na lista que está dentro da classe Banco
        banco.adicionarConta(conta);

        System.out.print("Deseja fazer um depósito? (s/n): ");
        String respostaDeposito = scanner.nextLine();

        if (respostaDeposito.equalsIgnoreCase("s")) {
            System.out.print("Valor do depósito: ");
            double valorDeposito = scanner.nextDouble();
            scanner.nextLine();

            conta.depositar(valorDeposito);
        }

        System.out.print("Deseja fazer um saque? (s/n): ");
        String respostaSaque = scanner.nextLine();

        if (respostaSaque.equalsIgnoreCase("s")) {
            System.out.print("Valor do saque: ");
            double valorSaque = scanner.nextDouble();
            scanner.nextLine();

            /*
             * Se "conta" for uma ContaCorrente, o Java chamará
             * automaticamente o sacar() da ContaCorrente.
             * Isso é polimorfismo.
             */
            if (conta.sacar(valorSaque)) {
                System.out.println("Saque realizado!");
            } else {
                System.out.println("Não foi possível realizar o saque.");
            }
        }

        System.out.print("\nDeseja cadastrar outra conta? (s/n): ");
        continuar = scanner.nextLine();
    }

    // Mostra as contas cadastradas, ordenadas pelo nome do titular
    System.out.println("\n--- CONTAS EM ORDEM ALFABÉTICA ---");
    banco.listarContasEmOrdemAlfabetica();

    scanner.close();
}

