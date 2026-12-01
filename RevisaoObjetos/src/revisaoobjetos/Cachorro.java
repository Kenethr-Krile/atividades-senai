
package revisaoobjetos;

/**
 Exercício 2: Adicionando Comportamento Simples Crie uma classe Cachorro com os
atributos nome e raca. Adicione um método vazio chamado latir() que apenas imprime
"Au au!" no console. Na classe principal, instancie o cachorro, defina seu nome e raça, e
chame o método latir().
 */
public class Cachorro {
    String nome;
    String raca;
    
    public void latir(){
        System.out.println("Au Au!");
    }
    public static void main(String args[]) {
        Cachorro dog = new Cachorro();
        dog.nome = "Salsicha";
        dog.raca = "German Shepherd";
        
        dog.latir();
    }
}
