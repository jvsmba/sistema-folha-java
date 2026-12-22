import java.text.NumberFormat;
import java.util.Locale;

public class FuncionarioProducao extends Funcionario {

    private int totalPecas;
    private double valorUnitario;

    public FuncionarioProducao(int codigoMatricula, String nomeCompleto, int totalPecas, double valorUnitario) {
        super(codigoMatricula, nomeCompleto);
        definirTotalPecas(totalPecas);
        definirValorUnitario(valorUnitario);
    }

    public int obterTotalPecas() {
        return totalPecas;
    }

    public void definirTotalPecas(int totalPecas) {
        if (totalPecas < 0) {
            throw new IllegalArgumentException("A quantidade de peças não pode ser negativa.");
        }
        this.totalPecas = totalPecas;
    }

    public double obterValorUnitario() {
        return valorUnitario;
    }

    public void definirValorUnitario(double valorUnitario) {
        if (valorUnitario < 0) {
            throw new IllegalArgumentException("O valor por peça não pode ser negativo.");
        }
        this.valorUnitario = valorUnitario;
    }

    public double calcularBonusProducao() {
        return totalPecas * valorUnitario;
    }

    @Override
    public double calcularRemuneracaoTotal() {
        return obterSalarioBase() + calcularBonusProducao();
    }

    @Override
    public String obterCategoria() {
        return "Produção";
    }

    @Override
    protected String detalharAdicional() {
        NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        return "Produtividade (" + moeda.format(calcularBonusProducao()) + ")";
    }
}
