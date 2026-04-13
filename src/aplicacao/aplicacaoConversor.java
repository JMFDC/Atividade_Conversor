package aplicacao;

import java.util.Scanner;
import java.util.Locale;

import temperaturas.*;
import moedas.*;

public class aplicacaoConversor {
    private Scanner input;
    private ConversorTemp conversorT;
    private ConversorMoeda conversorM;

    public void executa() {
        String escalaOrigem, escalaDestino;
        double temperaturaOrigem, moedaOrigem;
        Conversor conversor;

        input = new Scanner(System.in);
        input.useLocale(Locale.ENGLISH);
        System.out.println("====================");
        System.out.println("Welcome to the Unit Converter!");
        System.out.println("(working title)");
        System.out.println("====================");

        System.out.println("Which type of units do you wish to convert?");
        System.out.println("[0] Exit system");
        System.out.println("[1] Temperature units");
        System.out.println("[2] Currency");
        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {
            case 0:
                break;
            case 1:
                System.out.println("====================");
                System.out.println("Temperature measurements available: ");
                System.out.println("C - Celsius, K - Kelvin, F - Fahreiheit, R - Rankine");
                System.out.print("Type the desired unit of origin: ");
                escalaOrigem = input.nextLine().toUpperCase();
                System.out.print("Type the desired ending unit: ");
                escalaDestino = input.nextLine().toUpperCase();
                conversor = temperature(escalaOrigem, escalaDestino);
                if(conversor == null)
                    System.out.println("Invalid unit");
                else {
                    System.out.println("Type the value in " + conversor.nomeOrigem());
                    System.out.println("to be converted into " + conversor.nomeDestino() + ": ");
                    temperaturaOrigem = input.nextDouble();
                    input.nextLine();
                    conversorT = new ConversorTemp(escalaOrigem, escalaDestino);
                    conversorT.setConversor(conversor);
                    String texto = conversorT.textoTemperaturaConvertida(temperaturaOrigem);
                    System.out.println(texto);
                }
                break;
            case 2:
                System.out.println("====================");
                System.out.println("Currency units available: ");
                System.out.println("R - Real, D - American Dollar, E - Euro");
                System.out.print("Type the desired currency of origin: ");
                escalaOrigem = input.nextLine().toUpperCase();
                System.out.print("Type the desired ending currency: ");
                escalaDestino = input.nextLine().toUpperCase();
                conversor = currency(escalaOrigem, escalaDestino);
                if(conversor == null)
                    System.out.println("Invalid unit");
                else {
                    System.out.println("Type the value in " + conversor.nomeOrigem());
                    System.out.println("to be converted into " + conversor.nomeDestino() + ": ");
                    moedaOrigem = input.nextDouble();
                    input.nextLine();
                    conversorM = new ConversorMoeda(escalaOrigem, escalaDestino);
                    conversorM.setConversor(conversor);
                    String texto = conversorM.textoMoedaConvertida(moedaOrigem);
                    System.out.println(texto);
                }
                break;    
        }
    }

    private Conversor temperature(String origem, String destino) {
        Conversor resposta = null;
        switch(origem) {
            case "C":
                switch(destino) {
                    case "c":
                        break;
                    case "K":
                        resposta = new CelsiusKelvin();
                        break;
                    case "F":
                        //resposta = new CelsiusFahreiheit();
                        break;
                    case "R":
                        //resposta = new CelsiusRankine();
                        break;
                    default:
                        resposta = null;
                }
                break;
            case "K":
                switch(destino) {
                    case "c":
                        //resposta = new KelvinCelsius();
                        break;
                    case "K":
                        break;
                    case "F":
                        //resposta = new KelvinFahreiheit();
                        break;
                    case "R":
                        //resposta = new KelvinRankine();
                        break;
                    default:
                        resposta = null;
                }
                break;
            case "F":
                switch(destino) {
                    case "c":
                        //resposta = new FahreiheitCelsius();
                        break;
                    case "K":
                        //resposta = new FahreiheitKelvin();
                        break;
                    case "F":
                        break;
                    case "R":
                        //resposta = new FahreiheitRankine();
                        break;
                    default:
                        resposta = null;
                }
                break;
            case "R" :
                switch(destino) {
                    case "c":
                        resposta = new RankineCelsius();
                        break;
                    case "K":
                        //resposta = new RankineKelvin();
                        break;
                    case "F":
                        //resposta = new RankineFahreiheit();
                        break;
                    case "R":
                        break;
                    default:
                        resposta = null;
                }
                break;
        }
        return resposta;
    }

    private Conversor currency(String origem, String destino) {
        Conversor resposta = null;
        switch(origem) {
            case "R":
                switch(destino) {
                    case "R":
                        break;
                    case "D":
                        resposta = new RealDollar();
                        break;
                    case "E":
                        //resposta = new RealEuro();
                        break;
                    default:
                        resposta = null;
                }
                break;
            case "D":
                switch(destino) {
                    case "R":
                        //resposta = new DollarReal();
                        break;
                    case "D":
                        break;
                    case "E":
                        //resposta = new DollarEuro();
                        break;
                    default:
                        resposta = null;
                }
                break;
            case "E":
                switch(destino) {
                    case "R":
                        //resposta = new EuroReal();
                        break;
                    case "D":
                        //resposta = new EuroDollar();
                        break;
                    case "E":
                        break;
                    default:
                        resposta = null;
                }
                break;
        }
        return resposta;
    }
}
