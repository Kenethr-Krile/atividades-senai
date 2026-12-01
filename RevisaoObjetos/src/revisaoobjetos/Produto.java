
package revisaoobjetos;
/*
Exercício 1: Criação e Atribuição Básica Crie uma classe Produto com os atributos
nome (String) e preco (double). Em seguida, crie uma classe principal (Main), instancie um
objeto do tipo Produto, atribua valores diretamente aos seus atributos (ex: produto.nome
= "Notebook") e imprima esses valores no console.
*/
public class Produto {
    String nome;
    double preco;
    
    public void print(){
        System.out.printf("Nome do Produto: %s\nValor: %.2f\n", nome,preco);
    }
    
    public static void main(String args[]) {
        Produto prod = new Produto();
        prod.nome = "notebook";
        prod.preco = 3599.00;
    
        prod.print();
    }
}
