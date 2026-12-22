import java.text.NumberFormat;
import java.util.Locale;

public class FuncionarioComissionado extends Funcionario {

    private double totalVendido;
    private double taxaComissao;

    public FuncionarioComissionado(int codigoMatricula, String nomeCompleto, double totalVendido, double taxaComissao) {
        super(codigoMatricula, nomeCompleto);
        definirTotalVendido(totalVendido);
        definirTaxaComissao(taxaComissao);
    }

    public double obterTotalVendido() {
        return totalVendido;
    }

    public void definirTotalVendido(double totalVendido) {
        if (totalVendido < 0) {
            throw new IllegalArgumentException("O total de vendas não pode ser menor que zero.");
        }
        this.totalVendido = totalVendido;
    }

    public double obterTaxaComissao() {
        return taxaComissao;
    }

    public void definirTaxaComissao(double taxaComissao) {
        if (taxaComissao < 0 || taxaComissao > 100) {
            throw new IllegalArgumentException("A taxa de comissão deve ficar entre 0% e 100%.");
        }
        this.taxaComissao = taxaComissao;
    }

    public double calcularBonusVendas() {
        return (totalVendido * taxaComissao) / 100.0;
    }

    @Override
    public double calcularRemuneracaoTotal() {
        return obterSalarioBase() + calcularBonusVendas();
    }

    @Override
    public String obterCategoria() {
        return "Comissionado";
    }

    @Override
    protected String detalharAdicional() {
        NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        return "Comissão (" + moeda.format(calcularBonusVendas()) + ")";
    }
}
