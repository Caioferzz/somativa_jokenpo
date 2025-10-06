package br.com.senai.sp.jandira.ds1t.jokenpoapp.model;

import java.util.Random;
import java.util.Scanner;

public class SistemaDoJogo {

    int escolhaDoJogador;
    String jogada;
    int escolhaDoComputador;
    String jogadaDoComputador;
    String vencedorPerdedorOuEmpate;
    String reiniciarJogo;

    public void registrarEscolhaDoJogador(){
        System.out.println("-----------------------------");
        System.out.println("*** Vamos Jogar Jokenpô! ***");
        System.out.println("-----------------------------");
        System.out.println("Escolha uma das opções: ");
        System.out.println("(1)Papel");
        System.out.println("(2)Pedra");
        System.out.println("(3)Tesoura");
        System.out.println("-----------------------------");
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite sua escolha: ");
        escolhaDoJogador = leitor.nextInt();
        System.out.println("");

        obterDecisaoDojogador();
    }
    public void obterDecisaoDojogador(){
        if (escolhaDoJogador == 1){
            jogada = "Papel";
        } else if (escolhaDoJogador == 2){
            jogada = "Pedra";
        }
        else{
            jogada = "Tesoura";
        }

        obterDecisaoDoComputador();
    }
    public void obterDecisaoDoComputador(){
        Random aleatorio = new Random();
        escolhaDoComputador = aleatorio.nextInt(3)+1;

        if (escolhaDoComputador == 1){
            jogadaDoComputador = "Papel";
        } else if (escolhaDoComputador == 2){
            jogadaDoComputador = "Pedra";
        }
        else{
            jogadaDoComputador = "Tesoura";
        }

        determinarConfronto();
    }
    public void determinarConfronto(){
        if (escolhaDoJogador == 1 && escolhaDoComputador == 1){
            vencedorPerdedorOuEmpate = "* * * E M P A T E * * *";
        }
        else if (escolhaDoJogador == 1 && escolhaDoComputador == 2){
            vencedorPerdedorOuEmpate = "* * * V O C Ê   V E N C E U ! ! ! * * *";
        }
        else if (escolhaDoJogador == 1 && escolhaDoComputador == 3){
            vencedorPerdedorOuEmpate = "* * * V O C Ê  P E R D E U ! ! ! * * *";
        }
        else if (escolhaDoJogador == 2 && escolhaDoComputador == 1){
            vencedorPerdedorOuEmpate = "* * * V O C Ê  P E R D E U ! ! ! * * *";
        }
        else if (escolhaDoJogador == 2 && escolhaDoComputador == 2){
            vencedorPerdedorOuEmpate = "* * * E M P A T E * * *";
        }
        else if (escolhaDoJogador == 2 && escolhaDoComputador == 3){
            vencedorPerdedorOuEmpate = "* * * V O C Ê  V E N C E U ! ! ! * * *";
        }
        else if (escolhaDoJogador == 3 && escolhaDoComputador == 1){
            vencedorPerdedorOuEmpate = "* * * V O C Ê  V E N C E U ! ! ! * * *";
        }
        else if (escolhaDoJogador == 3 && escolhaDoComputador == 2){
            vencedorPerdedorOuEmpate = "* * * V O C Ê  P E R D E U ! ! ! * * *";
        }
        else{
            vencedorPerdedorOuEmpate = "* * * E M P A T E * * *";
        }

        exibirResultado();
    }
    public void exibirResultado(){
        System.out.println("Você escolheu: " + jogada);
        System.out.println("O computador escolheu: " +jogadaDoComputador);
        System.out.println("");
        System.out.println(vencedorPerdedorOuEmpate);
        System.out.println("");

        jogarNovamente();
    }
    public void jogarNovamente(){
        Scanner leitor = new Scanner(System.in);
        System.out.print("Jogar novamente (S/N)?" );
        reiniciarJogo = leitor.nextLine();

        if (reiniciarJogo.equalsIgnoreCase("S")){
           registrarEscolhaDoJogador();
        }
        else {
            System.out.println("Encerrado");
        }
    }

}
