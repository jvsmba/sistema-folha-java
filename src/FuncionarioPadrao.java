public class FuncionarioPadrao extends Funcionario {

    public FuncionarioPadrao(int codigoMatricula, String nomeCompleto) {
        super(codigoMatricula, nomeCompleto);
    }

    @Override
    public double calcularRemuneracaoTotal() {
        return obterSalarioBase();
    }

    @Override
    public String obterCategoria() {
        return "Padrão";
    }
}
