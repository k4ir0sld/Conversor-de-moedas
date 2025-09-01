import java.util.Scanner;

public class Conversor {

    String moeda_origem;
    String moeda_destino;
    double valor_cotacao;
    double valor_convertido;

    public void obterDados() {
        Scanner leitorString = new Scanner(System.in);
        Scanner leitordouble = new Scanner(System.in);

        System.out.println("Qual é a moeda que você possui? ");
        moeda_origem = leitorString.nextLine();

        System.out.println("Para qual moeda você deseja converter? ");
        moeda_destino = leitorString.nextLine();

        System.out.println("Qual o valor da cotação de 1 " + moeda_destino + " em " + moeda_origem + "? ");
        valor_cotacao = leitordouble.nextDouble();

        calcularConversor();

    }

    public void calcularConversor(){
        valor_convertido =  1 / valor_cotacao;

        exibirResultados();

    }

    public void exibirResultados(){
        String valor_convertido_com_dois_decimais = String.format("%.2f", valor_convertido);
        System.out.println("1 " + moeda_origem + " = " + valor_convertido_com_dois_decimais  + " " + moeda_destino);

    }


}