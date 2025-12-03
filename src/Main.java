public class Main {
    public static void main(String[] args) {
        //Cria a instancia da classe que controla o texto que aparece e retorna o dado inserido
        MyScanner controleDePerguntas = new MyScanner();
        // Cria o controlador que contem a logica de negocios
        SistemaCTR controlador = new SistemaCTR();
        // Cria o objeto que representa o estacionamento
        EstacionamentoVO estacionamentoDafirma1 = new EstacionamentoVO(5);
        // Variável para manter o loop do menu rodando
        boolean execultando = true;
        // Exibe as opções do menu para o usuario
        while (execultando) {
            System.out.print("\n\nSeja muito bem vindo no sistema de estacionamento!, o que deseja fazer ?");
            System.out.print("\n\n1) Colocar um carro 2) Tirar um carro 3) Mostrar quantidade de vagas disponiveis 4) Mostrar todos os veiculos");
            // Usa a classe MyScanner para mostrar a pergunta final e preparar a leitura
            controleDePerguntas.criarPerguntas("\n5) pesquisar veiculo por placa 6) relatorio de faturamento 7) sair do programa: ");
            // Le a resposta do usuario e decide qual método chamar no controlador
            switch (controleDePerguntas.lerLinha()) {
                case "1" -> controlador.inserirCarro(controleDePerguntas, estacionamentoDafirma1);
                case "2" -> controlador.retirarCarro(controleDePerguntas, estacionamentoDafirma1);
                case "3" -> controlador.mostrarVagasDisponiveis(estacionamentoDafirma1);
                case "4" -> controlador.mostrarVeiculosEstacionados(estacionamentoDafirma1);
                case "5" -> controlador.pesquisarVeiculoPorPlaca(controleDePerguntas, estacionamentoDafirma1);
                case "6" -> controlador.mostrarTotalArrecadado(controleDePerguntas, estacionamentoDafirma1);
                // Se digitar "7", encerra o loop
                case "7" -> {
                    execultando = false;
                    System.out.print("saindo...");
                }
                default -> throw new AssertionError();
            }
        }
    }
}
