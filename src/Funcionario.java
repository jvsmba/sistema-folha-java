import java.text.NumberFormat;
import java.util.Locale;

public abstract class Funcionario {

    private static final double PISO_SALARIAL = 2000.00;

    private int codigoMatricula;
    private String nomeCompleto;
    private double salarioBase;

    public Funcionario(int codigoMatricula, String nomeCompleto) {
        this.definirCodigoMatricula(codigoMatricula);
        this.definirNomeCompleto(nomeCompleto);
        this.salarioBase = PISO_SALARIAL;
    }

    public int obterCodigoMatricula() {
        return codigoMatricula;
    }

    public void definirCodigoMatricula(int codigoMatricula) {
        if (codigoMatricula <= 0) {
            throw new IllegalArgumentException("Matrícula deve ser um número positivo.");
        }
        this.codigoMatricula = codigoMatricula;
    }

    public String obterNomeCompleto() {
        return nomeCompleto;
    }

    public void definirNomeCompleto(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do funcionário é obrigatório.");
        }
        this.nomeCompleto = nomeCompleto.trim();
    }

    public double obterSalarioBase() {
        return salarioBase;
    }

    public void definirSalarioBase(double salarioBase) {
        if (salarioBase < 0) {
            throw new IllegalArgumentException("O salário base não pode ser negativo.");
        }
        this.salarioBase = salarioBase;
    }

    public abstract double calcularRemuneracaoTotal();

    public abstract String obterCategoria();

    protected String detalharAdicional() {
        return "Sem acréscimos";
    }

    public String gerarResumoPagamento() {
        NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        return String.format(
            "Matrícula: %d | Nome: %s | Vínculo: %s%n" +
            "Salário Base: %s | Adicional: %s | Total a Receber: %s",
            codigoMatricula,
            nomeCompleto,
            obterCategoria(),
            moeda.format(salarioBase),
            detalharAdicional(),
            moeda.format(calcularRemuneracaoTotal())
        );
    }
}
