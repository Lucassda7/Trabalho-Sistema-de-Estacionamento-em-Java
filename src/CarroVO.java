import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class CarroVO {
    // Atributos do carr
    private String placa;
    private String modeloCarro;
    // Controle de tempo
    private LocalTime horaDeEntrada;
    private LocalTime horaDeSaida;
    private LocalDate dataDeEntrada;
    private LocalDate dataDeSaida;
    // Quanto este carro especifico pagou
    private BigDecimal totalAPagar = new BigDecimal("0");

    // Métodos padrões para acessar (Get) e modificar (Set) os dados privados acima
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModeloCarro() {
        return modeloCarro;
    }

    public void setModeloCarro(String modeloCarro) {
        this.modeloCarro = modeloCarro;
    }

    public LocalTime getHoraDeEntrada() {
        return horaDeEntrada;
    }

    public void setHoraDeEntrada(LocalTime horaDeEntrada) {
        this.horaDeEntrada = horaDeEntrada;
    }

    public LocalTime getHoraDeSaida() {
        return horaDeSaida;
    }

    public void setHoraDeSaida(LocalTime horaDeSaida) {
        this.horaDeSaida = horaDeSaida;
    }

    public LocalDate getDataDeEntrada() {
        return dataDeEntrada;
    }

    public void setDataDeEntrada(LocalDate dataDeEntrada) {
        this.dataDeEntrada = dataDeEntrada;
    }

    public LocalDate getDataDeSaida() {
        return dataDeSaida;
    }

    public void setDataDeSaida(LocalDate dataDeSaida) {
        this.dataDeSaida = dataDeSaida;
    }

    public BigDecimal getTotalAPagar() {
        return totalAPagar;
    }

    public void setTotalAPagar(BigDecimal totalAPagar) {
        this.totalAPagar = totalAPagar;
    }
}
