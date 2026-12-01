
package revisaoobjetos;

/**
Exercício 3: Múltiplas Instâncias Crie uma classe Livro com os atributos titulo,
autor e numeroPaginas. Na classe principal, instancie três objetos diferentes desta
mesma classe. Preencha os dados de cada um com informações distintas e imprima o título
e o autor dos três livros em formato de lista.
 */
public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;
    
    public void print(){
        System.out.printf("Titulo: %s\nAutor: %s\nNumero de Paginas: %d\n\n", titulo,autor,numeroPaginas);
    }
    
    public static void main(String args[]) {
        Livro liv1 = new Livro();
        Livro liv2 = new Livro();
        Livro liv3 = new Livro();
        
        liv1.titulo = "Harry Potter e a Pedra";
        liv2.titulo = "Harry Potter e o fumodromo secreto";
        liv3.titulo = "Harry Potter e o Prisioneiro da Boca";
        
        liv1.autor = "J.K Howling";
        liv2.autor = "J.K Howling";
        liv3.autor = "J.K Howling";
        
        liv1.numeroPaginas = 250;
        liv2.numeroPaginas = 350;
        liv3.numeroPaginas = 450;
    
        liv1.print();
        liv2.print();
        liv3.print();
    }
}
