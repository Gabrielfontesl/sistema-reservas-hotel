import java.util.Locale;
import java.util.Scanner;

/**
 * Sistema de controle de reservas de hotel em console.
 * As reservas ficam em um vetor fixo, controlado por um contador de quantidade.
 */
public class SistemaReservas {

    private static final int CAPACIDADE = 10;
    private static final String[] TIPOS_QUARTO = {"Standard", "Luxo", "Presidencial"};

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Reserva[] reservas = new Reserva[CAPACIDADE];
        int quantidade = 0;
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ", 1, 5);

            switch (opcao) {
                case 1:
                    if (cadastrarReserva(reservas, quantidade)) {
                        quantidade++;
                    }
                    break;
                case 2:
                    listarReservas(reservas, quantidade);
                    break;
                case 3:
                    buscarPorNome(reservas, quantidade);
                    break;
                case 4:
                    ordenarPorDiasDecrescente(reservas, quantidade);
                    break;
                case 5:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    // inalcançável: lerInteiro só aceita valores de 1 a 5
                    break;
            }
        } while (opcao != 5);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== RESERVAS DE HOTEL =====");
        System.out.println("1. Nova reserva");
        System.out.println("2. Listar reservas");
        System.out.println("3. Buscar reserva por nome do hóspede");
        System.out.println("4. Ordenar reservas por número de dias (decrescente)");
        System.out.println("5. Sair");
    }

    // ---------- Operações do menu ----------

    /** Lê os dados, pede confirmação e grava a reserva na próxima posição livre. */
    private static boolean cadastrarReserva(Reserva[] reservas, int quantidade) {
        if (quantidade == reservas.length) {
            System.out.println("Capacidade máxima de " + reservas.length + " reservas atingida.");
            return false;
        }

        String nome = lerTextoObrigatorio("Nome do hóspede: ");
        String tipoQuarto = lerTipoQuarto();

        Reserva reserva;
        if (lerSimNao("Usar estadia padrão (1 dia e diária de tabela do quarto)? (s/n): ")) {
            reserva = new Reserva(nome, tipoQuarto);
        } else {
            int dias = lerInteiro("Número de dias de estadia: ", 1, Integer.MAX_VALUE);
            double diaria = lerValorPositivo("Valor da diária: ");
            reserva = new Reserva(nome, tipoQuarto, dias, diaria);
        }

        System.out.println("\nConfira a reserva:\n" + reserva);
        if (!lerSimNao("Confirmar cadastro? (s/n): ")) {
            System.out.println("Cadastro cancelado.");
            return false;
        }

        reservas[quantidade] = reserva;
        System.out.println("Reserva cadastrada com sucesso! (" + (quantidade + 1) + "/" + reservas.length + ")");
        return true;
    }

    private static void listarReservas(Reserva[] reservas, int quantidade) {
        if (quantidade == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }
        System.out.println("\n--- Reservas cadastradas (" + quantidade + ") ---");
        for (int i = 0; i < quantidade; i++) {
            System.out.println((i + 1) + ". " + reservas[i]);
        }
    }

    /** Busca por parte do nome, sem diferenciar maiúsculas de minúsculas. */
    private static void buscarPorNome(Reserva[] reservas, int quantidade) {
        if (quantidade == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        String digitado = lerTextoObrigatorio("Nome (ou parte do nome) do hóspede: ");
        String termo = digitado.toLowerCase(Locale.ROOT);
        int encontradas = 0;

        for (int i = 0; i < quantidade; i++) {
            if (reservas[i].getNomeHospede().toLowerCase(Locale.ROOT).contains(termo)) {
                System.out.println(reservas[i]);
                encontradas++;
            }
        }

        System.out.println(encontradas == 0
                ? "Nenhuma reserva encontrada para \"" + digitado + "\"."
                : encontradas + " reserva(s) encontrada(s).");
    }

    /** Bubble Sort decrescente pelo número de dias, apenas nas posições ocupadas. */
    private static void ordenarPorDiasDecrescente(Reserva[] reservas, int quantidade) {
        if (quantidade == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        for (int i = 0; i < quantidade - 1; i++) {
            boolean houveTroca = false;
            for (int j = 0; j < quantidade - 1 - i; j++) {
                if (reservas[j].getNumeroDias() < reservas[j + 1].getNumeroDias()) {
                    Reserva aux = reservas[j];
                    reservas[j] = reservas[j + 1];
                    reservas[j + 1] = aux;
                    houveTroca = true;
                }
            }
            if (!houveTroca) {
                break;
            }
        }

        System.out.println("Reservas ordenadas por número de dias (maior para menor).");
        listarReservas(reservas, quantidade);
    }

    // ---------- Leitura e validação de entradas ----------

    private static int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // tratado na mensagem abaixo
            }
            System.out.println(maximo == Integer.MAX_VALUE
                    ? "Valor inválido. Informe um número inteiro a partir de " + minimo + "."
                    : "Valor inválido. Informe um número inteiro de " + minimo + " a " + maximo + ".");
        }
    }

    private static double lerValorPositivo(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (valor > 0 && !Double.isInfinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // tratado na mensagem abaixo
            }
            System.out.println("Valor inválido. Informe um número maior que zero (ex.: 350,00).");
        }
    }

    private static String lerTextoObrigatorio(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este campo não pode ficar vazio.");
        }
    }

    private static String lerTipoQuarto() {
        System.out.println("Tipo do quarto:");
        for (int i = 0; i < TIPOS_QUARTO.length; i++) {
            System.out.println("  " + (i + 1) + ". " + TIPOS_QUARTO[i]);
        }
        int escolha = lerInteiro("Escolha o tipo: ", 1, TIPOS_QUARTO.length);
        return TIPOS_QUARTO[escolha - 1];
    }

    private static boolean lerSimNao(String mensagem) {
        while (true) {
            String resposta = lerTextoObrigatorio(mensagem).toLowerCase(Locale.ROOT);
            if (resposta.equals("s")) {
                return true;
            }
            if (resposta.equals("n")) {
                return false;
            }
            System.out.println("Responda com s ou n.");
        }
    }
}
