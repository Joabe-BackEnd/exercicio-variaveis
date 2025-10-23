import java.util.Scanner;

public class exercicioVariaveis {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja muito bem vindo(a)!");
        System.out.println("Por gentileza, preencha os dados corretamente (favor utilizar vírgulas em números decimais).");

        System.out.println("Nome completo: ");
        String nome = scanner.nextLine();

        System.out.println("CPF (123.456.789-10) : ");
        String cpf = scanner.nextLine();

        System.out.println("Idade: ");
        int idade = scanner.nextInt();

        System.out.println("Peso (quilos): ");
        double peso = scanner.nextDouble();

        System.out.println("Altura (metros): ");
        double altura = scanner.nextDouble();
        scanner.nextLine();

        // por algum motivo o código estava pulando a leitura do estado civil, então busquei ajuda no google
        // a resposta foi essa linha 25, não entendi muito bem mas deu certo

        System.out.println("Estado civil (solteiro ou casado): ");
        String estadocivil = scanner.nextLine();

        System.out.println("Muito bem! Aqui estão seus dados: ");

        System.out.println("Nome: "+ nome);
        System.out.println("CPF: "+ cpf);
        System.out.println("Idade: "+ idade);
        System.out.println("Peso: "+ peso);
        System.out.println("Altura: "+ altura);
        System.out.println("Estado civil: "+ estadocivil);

    }
}
