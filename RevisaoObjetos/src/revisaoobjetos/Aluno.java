
package revisaoobjetos;

import java.util.Scanner;

/**
Exercício 5: Interação Simples no Main Crie uma classe Aluno com os atributos nome,
nota1 e nota2. Adicione um método calcularMedia() que retorna a média das duas
notas. Na classe principal, crie dois objetos Aluno, preencha seus dados e imprima qual
dos dois alunos obteve a maior média.
 */
public class Aluno {
    String nome;
    float nota1;
    float nota2;
    float media;
    
    public float calcularMedia(){
        media = (nota1 + nota2) / 2;
        
        return media;
    }
    
    public void print(){
        System.out.printf("\nNome do aluno: %s\nMedia:%.1f\n", nome, media);
    }
    
    public static void main(String args[]) {
        Scanner read = new Scanner(System.in);
        Aluno[] vetorAluno = new Aluno[2];
        
        for (int i = 0; i < vetorAluno.length; i++) {
            vetorAluno[i] = new Aluno();
            System.out.printf("Nome do aluno:");
            vetorAluno[i].nome = read.nextLine();
            System.out.printf("Nota 1:");
            vetorAluno[i].nota1 = read.nextFloat();
            System.out.printf("Nota 2:");
            vetorAluno[i].nota2 = read.nextFloat();
            read.nextLine();
            vetorAluno[i].media = vetorAluno[i].calcularMedia();
        }
        
        Aluno maiorAluno = vetorAluno[0];
        
        for (int i = 0; i < vetorAluno.length; i++) {
            vetorAluno[i].print();
        }
        
        for (int i = 1; i < vetorAluno.length; i++) {
            
            if(vetorAluno[i].media > maiorAluno.media){
                maiorAluno = vetorAluno[i];
            }
        }
        System.out.printf("\nO aluno com a maior media: %s\n\n",maiorAluno.nome);   
    }
}
