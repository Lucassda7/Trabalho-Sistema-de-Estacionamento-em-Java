import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class EstacionamentoVO {
    private int limiteDaVaga;
    // Lista de carros presentes
    private Set<CarroVO> vagas = new HashSet<>();
    // Lista de carros que já sairam
    private Set<CarroVO> historicoDasvagas = new HashSet<>();
    // Dinheiro total (BigDecimal é melhor para contar dinheiro que double/float)
    private BigDecimal totalArecadado = new  BigDecimal("0");

    public EstacionamentoVO(int limiteDaVaga) {
        this.limiteDaVaga = limiteDaVaga;
    }

    // Métodos padrões para acessar (Get) e modificar (Set) os dados privados acima
    public int getLimiteDaVaga() {
        return limiteDaVaga;
    }

    public void setLimiteDaVaga(int limiteDaVaga) {
        this.limiteDaVaga = limiteDaVaga;
    }

    public Set<CarroVO> getVagas() {
        return vagas;
    }

    public void setVagas(Set<CarroVO> vagas) {
        this.vagas = vagas;
    }

    public Set<CarroVO> getHistoricoDasvagas() {
        return historicoDasvagas;
    }

    public void setHistoricoDasvagas(Set<CarroVO> historicoDasvagas) {
        this.historicoDasvagas = historicoDasvagas;
    }

    public BigDecimal getTotalArecadado() {
        return totalArecadado;
    }

    public void setTotalArecadado(BigDecimal totalArecadado) {
        this.totalArecadado = totalArecadado;
    }
}
