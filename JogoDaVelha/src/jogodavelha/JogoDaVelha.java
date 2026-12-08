
package jogodavelha;

import java.util.Scanner;

public class JogoDaVelha {
        int numero;
        char simbolo;
        
    public static int getInt(Scanner read){
        while (true){
            try{
                return Integer.parseInt(read.nextLine().trim());
            }
            catch (NumberFormatException error){
                System.out.printf("Tipo de variavel informada incorreta, tente novamente!\n<:");
            }
        }
    }
    
    public static void testeVelha(){
        System.out.printf("\n/--------- Demonstracao do Grid para preenchimento ---------\\\n");
        System.out.printf("\n          | 1 | 2 | 3 |\n          | 4 | 5 | 6 |\n          | 7 | 8 | 9 |\n");
    }
    
    public static void printVelha(char[][] velha,int contadorVelha){
        System.out.printf("\n/--------- Turno Atual : %d ---------\\\n", contadorVelha + 1);
        System.out.printf("\n          | %c | %c | %c |\n          | %c | %c | %c |\n          | %c | %c | %c |\n",velha[0][0],velha[0][1],velha[0][2],velha[1][0],velha[1][1],velha[1][2],velha[2][0],velha[2][1],velha[2][2]);
    }
    
    public static void definirJogador(Scanner read, JogoDaVelha[] jogador){
        
        do{
            
            System.out.printf("Escolha qual jogador deseja ser.\n>Jogador 1 usa X.\n>Jogador 2 usa O.\nDigite o numero representando o jogador:");
            jogador[0].numero = getInt(read);
            switch (jogador[0].numero) {
                case 1 -> {
                    jogador[0].simbolo = 'X';
                    jogador[1].numero = 2;
                    jogador[1].simbolo = 'O';
                }
                case 2 -> {
                    jogador[0].simbolo = 'O';
                    jogador[1].numero = 1;
                    jogador[1].simbolo = 'X';
                }
                default -> System.out.println("Informacao incorreta! -- Preencha com 1 ou 2");
            }
        } while( jogador[0].numero > 2 || jogador[0].numero < 1 );    
    }
    public static void writeVelha(Scanner read, JogoDaVelha[] jogador, char[][] velha, int jogadorAtual ){
        int currentPlayer = jogadorAtual - 1;
        int posicao;
        testeVelha();
        System.out.printf("\nJogador Atual: %d",jogador[currentPlayer].numero);
        do{
        
            do{
                System.out.printf("\nEscolha uma posicao na grid de 1 a 9:");
                posicao = getInt(read);
                if(posicao > 9 || posicao < 1){
                    System.out.printf("Informacao incorreta, escolha dentro do limite de opcoes da grid.");
                }
            } while(posicao > 9 || posicao < 1);

            switch (posicao){
                case 1: 
                    if (velha[0][0] == ' ' ){
                        velha[0][0] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 2 : 
                    if (velha[0][1] == ' ' ){
                        velha[0][1] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 3 : 
                    if (velha[0][2] == ' ' ){
                        velha[0][2] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 4 : 
                    if (velha[1][0] == ' ' ){
                        velha[1][0] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 5 : 
                    if (velha[1][1] == ' ' ){
                        velha[1][1] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 6 : 
                    if (velha[1][2] == ' ' ){
                        velha[1][2] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 7 : 
                    if (velha[2][0] == ' ' ){
                        velha[2][0] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 8 : 
                    if (velha[2][1] == ' ' ){
                        velha[2][1] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
                case 9 : 
                    if (velha[2][2] == ' ' ){
                        velha[2][2] = jogador[currentPlayer].simbolo;
                        return;
                    }
                    else{
                        System.out.printf("Casa ja preenchida, tente novamente!");
                        break;
                    }
            }
        } while(true);
        
    }
    
    public static int checarVitoria(char[][] velha){
        int vitorioso = 0;
        // Vitorias por linha.
        
        if( velha [0][0] == 'X' && velha[0][1] == 'X' && velha[0][2] == 'X' ){
            vitorioso = 1;
        }
        if( velha [1][0] == 'X' && velha[1][1] == 'X' && velha[1][2] == 'X' ){
            vitorioso = 1;
        }
        if( velha [2][0] == 'X' && velha[2][1] == 'X' && velha[2][2] == 'X' ){
            vitorioso = 1;
        }
        
        if( velha [0][0] == 'O' && velha[0][1] == 'O' && velha[0][2] == 'O' ){
            vitorioso = 2;
        }
        if( velha [1][0] == 'O' && velha[1][1] == 'O' && velha[1][2] == 'O' ){
            vitorioso = 2;
        }
        if( velha [2][0] == 'O' && velha[2][1] == 'O' && velha[2][2] == 'O' ){
            vitorioso = 2;
        }
        // Vitorias por Coluna.
        
        if( velha [0][0] == 'X' && velha[1][0] == 'X' && velha[2][0] == 'X' ){
            vitorioso = 1;
        }
        if( velha [0][1] == 'X' && velha[1][1] == 'X' && velha[2][1] == 'X' ){
            vitorioso = 1;
        }
        if( velha [0][2] == 'X' && velha[1][2] == 'X' && velha[2][2] == 'X' ){
            vitorioso = 1;
        }
        
        if( velha [0][0] == 'O' && velha[1][0] == 'O' && velha[2][0] == 'O' ){
            vitorioso = 2;
        }
        if( velha [0][1] == 'O' && velha[1][1] == 'O' && velha[2][1] == 'O' ){
            vitorioso = 2;
        }
        if( velha [0][2] == 'O' && velha[1][2] == 'O' && velha[2][2] == 'O' ){
            vitorioso = 2;
        }
        // Vitorias por Diagonais.
        if( velha [0][0] == 'X' && velha[1][1] == 'X' && velha[2][2] == 'X' ){
            vitorioso = 1;
        }
        if( velha [2][0] == 'X' && velha[1][1] == 'X' && velha[0][2] == 'X' ){
            vitorioso = 1;
        }
        if( velha [0][0] == 'O' && velha[1][1] == 'O' && velha[2][2] == 'O' ){
            vitorioso = 2;
        }
        if( velha [2][0] == 'O' && velha[1][1] == 'O' && velha[0][2] == 'O' ){
            vitorioso = 2;
        }
        
        return vitorioso;
    }
    
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        JogoDaVelha[] jogador = new JogoDaVelha[2];
        jogador[0] = new JogoDaVelha();
        jogador[1] = new JogoDaVelha();
        int jogadorAtual = 1, ganhador = 0;
        int opcao; 
        char[][] velha = new char[3][3];
        
        do{
            int contadorVelha = 0;
            definirJogador(read, jogador);

            for (int i = 0; i < 3; i++) {

                for (int j = 0; j < 3; j++) {
                    velha[i][j] = ' ';
                }
            }
            
            for (int i = 0; i < 9; i++) {

                if (i == 0){
                    printVelha(velha,contadorVelha);    
                }
                

                if(jogadorAtual == 1){
                    writeVelha(read, jogador, velha, jogadorAtual);
                    printVelha(velha,contadorVelha);
                    jogadorAtual = 2;

                }
                else if(jogadorAtual == 2){
                    writeVelha(read, jogador, velha, jogadorAtual);
                    printVelha(velha,contadorVelha);
                    jogadorAtual = 1;
                }

                ganhador = checarVitoria(velha);
                contadorVelha++;
                switch(ganhador){
                    case 1 -> System.out.printf("\n /----------- Ganhador Detectado !!! -----------\\\n\nJogador 1 ganhou!\n");
                    case 2 -> System.out.printf("\n /----------- Ganhador Detectado !!! -----------\\\n\nJogador 2 ganhou!\n");   
                }
                if (ganhador == 1 || ganhador == 2){
                    break;
                }
                
            }
            if (contadorVelha == 9 && ganhador == 0){
                 System.out.printf("\n /----------- Empate Detectado !!! -----------\\\n Sem ganhador nesta rodada!\n");
            }
                   
            
            
            System.out.printf("\nDeseja jogar outra partida?\n(1)Jogar Novamente.\n(2)Sair\n<:");
            opcao = getInt(read);
        } while (opcao != 2);
        
    }
    
}
