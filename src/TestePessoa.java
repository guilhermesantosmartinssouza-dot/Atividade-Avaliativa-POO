public class TestePessoa {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Guilherme Santos", 25, "\n12345678900");
        Pessoa pessoa2 = new Pessoa();

        pessoa2.alterarDados("Maria Souza", 30, "98765432100");

        System.out.println("Pessoa 1 ");
        System.out.println(pessoa1);

        System.out.println();

        System.out.println("Pessoa 2 ");
        System.out.println(pessoa2);
    }
}

