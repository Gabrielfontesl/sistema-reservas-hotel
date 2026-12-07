import java.text.NumberFormat;
import java.util.Locale;

/**
 * Reserva de hotel: hóspede, tipo de quarto, dias de estadia e valor da diária.
 * As regras de negócio (dias >= 1 e diária > 0) são garantidas pela própria classe.
 */
public class Reserva {

    private static final int DIAS_PADRAO = 1;
    private static final NumberFormat MOEDA =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;

    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        this.numeroDias = validarDias(numeroDias);
        this.valorDiaria = validarDiaria(valorDiaria);
    }

    /**
     * Sobrecarga: cadastro só com nome e tipo de quarto, usando 1 dia
     * e a diária padrão do tipo de quarto.
     */
    public Reserva(String nomeHospede, String tipoQuarto) {
        this(nomeHospede, tipoQuarto, DIAS_PADRAO, diariaPadrao(tipoQuarto));
    }

    /** Diária padrão de cada tipo de quarto, usada pela sobrecarga do construtor. */
    public static double diariaPadrao(String tipoQuarto) {
        switch (tipoQuarto) {
            case "Standard":
                return 250.0;
            case "Luxo":
                return 480.0;
            case "Presidencial":
                return 1200.0;
            default:
                throw new IllegalArgumentException("Tipo de quarto desconhecido: " + tipoQuarto);
        }
    }

    public double calcularValorTotal() {
        return numeroDias * valorDiaria;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public String getTipoQuarto() {
        return tipoQuarto;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    public int getNumeroDias() {
        return numeroDias;
    }

    public void setNumeroDias(int numeroDias) {
        this.numeroDias = validarDias(numeroDias);
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = validarDiaria(valorDiaria);
    }

    private static int validarDias(int numeroDias) {
        if (numeroDias < 1) {
            throw new IllegalArgumentException("O número de dias deve ser no mínimo 1.");
        }
        return numeroDias;
    }

    private static double validarDiaria(double valorDiaria) {
        if (!(valorDiaria > 0)) { // também recusa NaN
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero.");
        }
        return valorDiaria;
    }

    @Override
    public String toString() {
        return "Hóspede: " + nomeHospede
                + " | Quarto: " + tipoQuarto
                + " | Dias: " + numeroDias
                + " | Diária: " + MOEDA.format(valorDiaria)
                + " | Total: " + MOEDA.format(calcularValorTotal());
    }
}
