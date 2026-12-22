import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaFolha {

    private final List<Funcionario> listaFuncionarios = new ArrayList<>();
    private final Scanner leitor = new Scanner(System.in);

    public static void main(String[] args) {
        new SistemaFolha().iniciar();
    }

    public void iniciar() {
        int escolha = -1;

        while (escolha != 0) {
            mostrarOpcoes();
            escolha = capturarInteiro("Digite a opção desejada: ", 0, 4);

            switch (escolha) {
                case 1 -> registrarPadrao();
                case 2 -> registrarComissionado();
                case 3 -> registrarProducao();
                case 4 -> imprimirFolhaPagamento();
                case 0 -> System.out.println("\nSistema finalizado.");
            }
        }
        leitor.close();
    }

    private void mostrarOpcoes() {
        System.out.println("\n=== CONTROLE DE FOLHA DE PAGAMENTO ===");
        System.out.println("[1] Novo Funcionário Padrão");
        System.out.println("[2] Novo Funcionário Comissionado");
        System.out.println("[3] Novo Funcionário de Produção");
        System.out.println("[4] Emitir Relatório da Folha");
        System.out.println("[0] Encerrar");
        System.out.println("======================================");
    }

    private void registrarPadrao() {
        System.out.println("\n>> Cadastro: Vínculo Padrão");
        int mat = capturarMatriculaUnica();
        String nome = capturarTextoObrigatorio("Nome do funcionário: ");

        listaFuncionarios.add(new FuncionarioPadrao(mat, nome));
        System.out.println("Registro concluído com sucesso.");
    }

    private void registrarComissionado() {
        System.out.println("\n>> Cadastro: Vínculo Comissionado");
        int mat = capturarMatriculaUnica();
        String nome = capturarTextoObrigatorio("Nome do funcionário: ");
        double vendas = capturarDecimal("Total de vendas no mês (R$): ", 0, Double.MAX_VALUE);
        double percentual = capturarDecimal("Percentual de comissão (0 a 100): ", 0, 100);

        listaFuncionarios.add(new FuncionarioComissionado(mat, nome, vendas, percentual));
        System.out.println("Registro concluído com sucesso.");
    }

    private void registrarProducao() {
        System.out.println("\n>> Cadastro: Vínculo Produção");
        int mat = capturarMatriculaUnica();
        String nome = capturarTextoObrigatorio("Nome do funcionário: ");
        int pecas = capturarInteiro("Quantidade de peças produzidas: ", 0, Integer.MAX_VALUE);
        double valorPeca = capturarDecimal("Valor pago por peça (R$): ", 0, Double.MAX_VALUE);

        listaFuncionarios.add(new FuncionarioProducao(mat, nome, pecas, valorPeca));
        System.out.println("Registro concluído com sucesso.");
    }

    private void imprimirFolhaPagamento() {
        System.out.println("\n================ RELATÓRIO DA FOLHA ================");
        if (listaFuncionarios.isEmpty()) {
            System.out.println("Nenhum funcionário registrado até o momento.");
            return;
        }

        for (Funcionario f : listaFuncionarios) {
            System.out.println(f.gerarResumoPagamento());
            System.out.println("----------------------------------------------------");
        }
    }

    private int capturarMatriculaUnica() {
        while (true) {
            int mat = capturarInteiro("Número de matrícula: ", 1, Integer.MAX_VALUE);
            boolean duplicada = listaFuncionarios.stream()
                    .anyMatch(f -> f.obterCodigoMatricula() == mat);

            if (duplicada) {
                System.out.println("Aviso: esta matrícula já está em uso.");
            } else {
                return mat;
            }
        }
    }

    private String capturarTextoObrigatorio(String prompt) {
        while (true) {
            System.out.print(prompt);
            String texto = leitor.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Aviso: este campo não pode ficar em branco.");
        }
    }

    private int capturarInteiro(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int numero = Integer.parseInt(leitor.nextLine().trim());
                if (numero >= min && numero <= max) {
                    return numero;
                }
                System.out.println("Aviso: informe um valor entre " + min + " e " + max + ".");
            } catch (NumberFormatException ex) {
                System.out.println("Aviso: entrada inválida. Digite apenas números inteiros.");
            }
        }
    }

    private double capturarDecimal(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double numero = Double.parseDouble(leitor.nextLine().trim().replace(",", "."));
                if (numero >= min && numero <= max) {
                    return numero;
                }
                System.out.println("Aviso: valor fora da faixa permitida.");
            } catch (NumberFormatException ex) {
                System.out.println("Aviso: entrada inválida. Digite um valor numérico.");
            }
        }
    }
}
