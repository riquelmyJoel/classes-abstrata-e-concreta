class PessoaFisica extends Pessoa {

    // Propriedades exclusivas
    private String cpf;
    private String dataNascimento;

    public PessoaFisica(
            String nome,
            String endereco,
            String telefone,
            String cpf,
            String dataNascimento
    ) {
        super(nome, endereco, telefone);
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();

        System.out.println("CPF: " + cpf);
        System.out.println("Data de Nascimento: " + dataNascimento);
    }
}