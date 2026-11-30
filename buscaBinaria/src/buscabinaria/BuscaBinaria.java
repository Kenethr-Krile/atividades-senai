
package buscabinaria;

import java.util.ArrayList;
import java.util.Scanner;

public class BuscaBinaria {
    int  codigo;
    String nome;
    double preco;
    
    public static void exibirArray(int resultado, ArrayList<BuscaBinaria> lista) {
        if (resultado < 0){
            System.out.printf("Valor não foi encontrado!");
        }
        else{
            BuscaBinaria info = lista.get(resultado);
            System.out.printf("\nIndice: %d", resultado);
            System.out.printf("\nCodigo: %d",info.codigo);
            System.out.printf("\nNome: %s", info.nome);
            System.out.printf("\nPreco: %.2f", info.preco);
        }
        
    }
    public static void exibirArrayInteiro(ArrayList<BuscaBinaria> lista){
        for (int i = 0; i < lista.size(); i++) {
            BuscaBinaria list = lista.get(i);
            System.out.printf("\nIndice: %d", i);
            System.out.printf("\nCodigo: %d",list.codigo);
            System.out.printf("\nNome: %s", list.nome);
            System.out.printf("\nPreco: %.2f", list.preco);
            System.out.println("");
        }
            
            
        
    }
    public static int buscaBinariaRecursiva(ArrayList<BuscaBinaria> lista, int codigoAlvo, int inicio, int fim){
        if (inicio > fim) {
            return -1; 
        }

        int meio = inicio + (fim - inicio) / 2;
        int codigoMeio = lista.get(meio).codigo;

        if (codigoMeio == codigoAlvo) {
            return meio;
        } else if (codigoMeio < codigoAlvo) {
            return buscaBinariaRecursiva(lista, codigoAlvo, meio + 1, fim);
        } else {
            return buscaBinariaRecursiva(lista, codigoAlvo, inicio, meio - 1);
        }
    }
    
    public static void main(String[] args) {
        ArrayList<BuscaBinaria> lista = new ArrayList<>();
        Scanner read = new Scanner(System.in);
        
        for (int i = 0; i < 10; i++) {
            BuscaBinaria obj = new BuscaBinaria();
            obj.codigo = i+1;
            obj.nome = ("joao " + (i+1));
            obj.preco = (i + 1) + (i * 3);
            
            lista.add(obj);    
        }
        System.out.printf("Informe o valor que deseja encontrar dentro do array:");
        int codigoAlvo = read.nextInt();
        int resultado = buscaBinariaRecursiva(lista,codigoAlvo,0,lista.size()- 1);
        exibirArray(resultado, lista);
        
        System.out.printf("\n\nInformar toda a lista?\n(1)Sim\n(2)Nao\n<:");
        int alternativa = read.nextInt();
        if(alternativa == 1){
            exibirArrayInteiro(lista);
        }
        else{
            System.out.println("Boto fe");
        }
        
    }
    
}
