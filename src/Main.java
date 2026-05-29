public class Main {

    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica(
                "João",
                "Rua A",
                "99999-9999",
                "123.456.789-00",
                "10/05/2000"
        );

        PessoaJuridica pj = new PessoaJuridica(
                "Empresa XPTO",
                "Avenida Central",
                "88888-8888",
                "12.345.678/0001-99",
                "XPTO LTDA"
        );

        System.out.println("=== Pessoa Física ===");
        pf.exibirDados();

        System.out.println();

        System.out.println("=== Pessoa Jurídica ===");
        pj.exibirDados();
    }
}