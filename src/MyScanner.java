import java.util.Scanner;
//decidimos criar uma Classe scanner para otimizar e organizar o uso do scanner
//declarando objeto scanner
public class MyScanner {
    private final Scanner interacao = new Scanner(System.in);
    // Metodo para exibir um texto e iniciar o Scanner
    public void criarPerguntas(String textoExibido) {
        System.out.println(textoExibido);
    }

    // Metodo que retorna o objeto Scanner possam ler o que foi digitado
    public String lerLinha() {
        return interacao.nextLine();
    }
}
