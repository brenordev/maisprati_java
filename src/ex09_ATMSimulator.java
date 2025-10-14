// Exercício 09: A partir do console, este programa simula um **caixa eletrônico** com menu de opções
// (saldo, depósito, saque, extrato e sair). Mantém o menu ativo até a saída,
// usa switch-case para ramificar as ações e valida os valores digitados.
// As transações ficam registradas em memória e são exibidas no extrato.
// Cada linha está comentada de forma didática.

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class ex09_ATMSimulator {
    enum TipoTransacao { DEPOSITO, SAQUE};

    static final class Transacao {
        final LocalDateTime dataHora;
        final TipoTransacao tipo;
        final BigDecimal valor;
        final BigDecimal saldoApos;
        final String descricao;

        // Construtor que irá inicializar todos os campos que são imutaveis/finais
        Transacao(
                LocalDateTime dataHora,
                TipoTransacao tipo,
                BigDecimal valor,
                BigDecimal saldoApos,
                String descricao ) {
            this.dataHora = dataHora;
            this.tipo = tipo;
            this.valor = valor;
            this.saldoApos = saldoApos;
            this.descricao = descricao;
        }
    }

    static final class Conta {
        private BigDecimal saldo = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        private final ArrayList<Transacao> extrato = new ArrayList<>();

        public BigDecimal getSaldo() {
            return this.saldo;
        }

        public ArrayList<Transacao> getExtrato() {
            return this.extrato;
        }

        public void depositar(BigDecimal valor) {
            if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                        "Valor de depósito deve ser positivo"
                );
            }

            this.saldo = saldo.add(valor);
            this.registrar(TipoTransacao.DEPOSITO, valor, "Depósito em conta");
        }


        public void saque(BigDecimal valor) {
            if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                        "Valor de saque deve ser positivo"
                );
            };

            if (this.saldo.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                        "Valor de saque deve ser positivo"
                );
            }

            this.saldo = saldo.subtract(valor);
            this.registrar(TipoTransacao.SAQUE, valor, "Saque em caixa");
        }

        private void registrar(TipoTransacao tipo, BigDecimal valor, String descricao) {

        }

        private static void mostrarMenu() {
            String menu = "===== CAIXA ELETRÔNICO ===== \n 1) Saldo \n 2) Depósito \n 3) Saque em caixa \n 4) Extrato \n ============================";
            System.out.println(menu);
        }

        private static void pausar(Scanner in) {
            System.out.println("Precione enter para continuar...");
            in.nextLine();
        }

        private static void telaSaldo(Conta conta) {
            System.out.println("=== SALDO ===");
            System.out.println("Saldo atual: " + conta.saldo);
        }

        private static void telaDeposito(Scanner in, Conta conta) {
            System.out.println("=== DEPÓSITO ===");
            BigDecimal valor = in.nextBigDecimal();
            try {
                conta.depositar(valor);
                System.out.println("Depósito realizado com sucesso");
            } catch (IllegalArgumentException e) {
                System.out.println("Não é possível realizar o depósito" + e.getMessage());
            }
        }

        private static void telaSaque(Scanner in, Conta conta) {
            System.out.println("=== SAQUE ===");
            BigDecimal valor = in.nextBigDecimal();
            try {
                conta.saque(valor);
                System.out.println("Saque realizado com sucesso");
            } catch (IllegalArgumentException e) {
                System.out.println("Não é possível realizar o saque" + e.getMessage());
            }
        }

        public static void main(String[] args) {
            try (Scanner in = new Scanner(System.in)) {
                Conta conta = new Conta();

                boolean executando = true;
                while (executando) {
                    mostrarMenu();
                    int opcao = in.nextInt();
                    switch (opcao) {
                        case 1:
                            telaSaldo(conta);
                            pausar(in);
                        case 2:
                            telaDeposito(in, conta);
                            pausar(in);
                        case 3:
                            telaSaque(in, conta);
                            pausar(in);
                        case 4:
                            telaSaldo(conta);
                            pausar(in);
                        default:
                            System.out.println("Opção inválida, tente novamente");
                    }
                }
            }
        }
    }
}
