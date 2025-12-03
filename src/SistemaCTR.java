import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

// controlador principal com a logica de operações do estacionamento
// Contem os metodos para inserir carro, retirar carro (cobrar), listar e relatar.
public class SistemaCTR {

    @SuppressWarnings("StringEquality")
    // Insere um carro no estacionamento
    public void inserirCarro(MyScanner controleDePerguntas, EstacionamentoVO estacionamento){
        // Verifica limite de vagas
        if (estacionamento.getVagas().size() >= estacionamento.getLimiteDaVaga()){
            System.out.println("\nEstacionamento cheio, tente outra hora!");
            return;
        }

        CarroVO carro1 = new CarroVO();

        // Pergunta e armazena modelo
        controleDePerguntas.criarPerguntas("\nQual o modelo do seu carro ?: ");
        carro1.setModeloCarro(controleDePerguntas.lerLinha());

        // Pergunta e armazena placa
        controleDePerguntas.criarPerguntas("\nQual a placa do seu carro ?: ");
        carro1.setPlaca(controleDePerguntas.lerLinha());

        System.out.println("\nAdicionando carro ao estacionamento...");


        // Registra hora de entrada: permite simular ou usar hora atual
        // pedi ajuda ao gemini para implementar hora simulada
        controleDePerguntas.criarPerguntas("\nVoce quer registrar manualmente a hora de entrada? sim/não: ");
        String resposta = controleDePerguntas.lerLinha();

        if (resposta.equalsIgnoreCase("sim")){
            controleDePerguntas.criarPerguntas("Digite a hora de entrada (Formato HH:mm, ex: 14:30): ");
            String horaDigitada = controleDePerguntas.lerLinha();

            try {
                // implementei o metodo try para evitar que o programa quebre caso receber um formato invalido
                // Isso pode falhar se o usuário digitar algo fora do formato
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
                LocalTime horaSimulada = LocalTime.parse(horaDigitada, formato);

                carro1.setHoraDeEntrada(horaSimulada);
                carro1.setDataDeEntrada(LocalDate.now());

                System.out.println("Hora simulada registrada: " + horaSimulada);

            } catch (DateTimeParseException e) {
                // Se o usuario digitar a hora errada ou formato invalido
                // o código cai aqui automaticamente
                System.out.println("Formato de hora inválido! Usando hora atual do sistema.");
                carro1.setHoraDeEntrada(LocalTime.now());
                carro1.setDataDeEntrada(LocalDate.now());
            }

        } else { // Usa hora atual
            carro1.setHoraDeEntrada(LocalTime.now());
            carro1.setDataDeEntrada(LocalDate.now());
        }
        // Adiciona carro ao estacionamento
        estacionamento.getVagas().add(carro1);
    }
    // Retirar carro e cobrar
    public void retirarCarro(MyScanner controleDePerguntas, EstacionamentoVO estacionamento) {
        Set<CarroVO> vagas = estacionamento.getVagas();

        controleDePerguntas.criarPerguntas("\nDigite a placa do carro para saída: ");
        String placaBusca = controleDePerguntas.lerLinha();

        boolean carroEncontrado = false;
        CarroVO carroParaRemover = null;

        // Percorre o conjunto de vagas para achar a placa informada
        for (CarroVO carro : vagas) {
            if (carro.getPlaca().equalsIgnoreCase(placaBusca)) {
                carroEncontrado = true;
                carroParaRemover = carro;

                // Hora de saida simulado ou real
                controleDePerguntas.criarPerguntas("\nVoce quer registrar manualmente a hora de SAÍDA? sim/não: ");
                String resposta = controleDePerguntas.lerLinha();

                if (resposta.equalsIgnoreCase("sim")) {
                    controleDePerguntas.criarPerguntas("Digite a hora de saída (Formato HH:mm, ex: 16:00): ");
                    String horaDigitada = controleDePerguntas.lerLinha();

                    try {
                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
                        LocalTime horaSimulada = LocalTime.parse(horaDigitada, formato);

                        carro.setHoraDeSaida(horaSimulada);
                        carro.setDataDeSaida(LocalDate.now());

                        System.out.println("Hora de saída simulada registrada: " + horaSimulada);

                    } catch (DateTimeParseException e) {
                        System.out.println("Formato inválido! Usando hora atual.");
                        carro.setHoraDeSaida(LocalTime.now());
                        carro.setDataDeSaida(LocalDate.now());
                    }
                } else {
                    carro.setHoraDeSaida(LocalTime.now());
                    carro.setDataDeSaida(LocalDate.now());
                }
                // Calcula diferença de horas e minutos
                int horasComputadas = carro.getHoraDeSaida().getHour() - carro.getHoraDeEntrada().getHour();
                int minutosComputados = carro.getHoraDeSaida().getMinute() - carro.getHoraDeEntrada().getMinute();

                // Ajuste quando minutos negativos (ex: entrada 14:50, saída 15:10)
                if (minutosComputados < 0) {
                    minutosComputados += 60;
                    horasComputadas--;
                }

                if (horasComputadas < 0) {
                    horasComputadas = 0;
                }

                System.out.println("Tempo total: " + horasComputadas + "h " + minutosComputados + "m");

                // Regras de cobrança
                BigDecimal custoDaprimeiraHora = new BigDecimal("12.00");
                BigDecimal custoDaHoraAdicional = new BigDecimal("8.00");
                BigDecimal custoTotal;

                if (horasComputadas < 1) {
                    // Menos de 1 hora => cobra primeira hora
                    custoTotal = custoDaprimeiraHora;
                } else {
                    // Se existirem minutos extras arredonda para proxima hora
                    if (minutosComputados > 0) {
                        horasComputadas++;
                    }

                    int horasExtras = horasComputadas - 1;
                    BigDecimal valorExtras = custoDaHoraAdicional.multiply(new BigDecimal(horasExtras));
                    custoTotal = custoDaprimeiraHora.add(valorExtras);
                }

                System.out.println("Valor a pagar: R$ " + custoTotal);

                // Grava quanto o carro pagou
                carro.setTotalAPagar(custoTotal);

                // Atualiza o total arrecadado do estacionamento
                estacionamento.setTotalArecadado(
                        estacionamento.getTotalArecadado().add(custoTotal)
                );

                break; // sai do loop apos encontrar e processar o carro
            }
        }

        // Remoção do carro das vagas e adição ao historico feita fora do loop
        if (carroEncontrado && carroParaRemover != null) {
            vagas.remove(carroParaRemover);
            estacionamento.getHistoricoDasvagas().add(carroParaRemover);
            System.out.println("Carro retirado com sucesso!");
        } else {
            System.out.println("Carro não encontrado ou placa incorreta.");
        }
    }

    // Lista veiculos atualmente no estacionamento
    public void mostrarVeiculosEstacionados(EstacionamentoVO estacionamento){
        Set<CarroVO> vagas = estacionamento.getVagas();
        System.out.println("Lista de veiculos estacionados:");
        for (CarroVO carro  : vagas) {
            System.out.println("\nPlaca: " + carro.getPlaca());
        }
    }

    // Pesquisa um veiculo pela placa nas vagas
    public void pesquisarVeiculoPorPlaca(MyScanner controleDePerguntas, EstacionamentoVO estacionamento){
        Set<CarroVO> vagas = estacionamento.getVagas();
        controleDePerguntas.criarPerguntas("\nQual é a numeração da placa do carro que deseja pesquisar ?: ");
        String placa = controleDePerguntas.lerLinha();

        boolean carroExiste = false;

        for (CarroVO carro  : vagas) {
            if (carro.getPlaca().equalsIgnoreCase(placa)){
                System.out.println("\nO carro que possui a placa " + carro.getPlaca() + " esta no estacionamento");
                System.out.println("\nHora que ele foi registrado: " + carro.getHoraDeEntrada());
                carroExiste = true;
                break;
            }
        }

        if (!carroExiste) {
            System.out.println("\nO carro que possui a placa " + placa + " não esta no estacionamento");
        }
    }

    // Relatorio financeiro mostra total arrecadado e historico de pagamentos
    public void mostrarTotalArrecadado(MyScanner controleDePerguntas, EstacionamentoVO estacionamento){
        System.out.println("\nO estacionamento arrecadou R$ " + estacionamento.getTotalArecadado());

        // Mostra o historico de quem ja saiu e pagou
        Set<CarroVO> historico = estacionamento.getHistoricoDasvagas();
        for (CarroVO carro  : historico) {
            System.out.println("\nCarro " + carro.getPlaca() + " pagou R$ " + carro.getTotalAPagar());
        }
    }

    // Mostra vagas disponiveis e ocupadas
    public void mostrarVagasDisponiveis(EstacionamentoVO estacionamento) {
        int totalVagas = estacionamento.getLimiteDaVaga();
        int vagasOcupadas = estacionamento.getVagas().size();
        int disponiveis = totalVagas - vagasOcupadas;

        System.out.println("\n--- Status do Estacionamento ---");
        System.out.println("Total de vagas: " + totalVagas);
        System.out.println("Ocupadas: " + vagasOcupadas);
        System.out.println("Livres: " + disponiveis);
    }
}
