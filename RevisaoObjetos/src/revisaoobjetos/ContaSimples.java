
package revisaoobjetos;

/**
Exercício 4: Manipulação de Estado Crie uma classe ContaSimples com os atributos
titular (String) e saldo (double). Crie dois métodos: depositar(double valor) que
soma o valor ao saldo, e exibirSaldo() que imprime o saldo atual. Na classe principal,
instancie a conta, defina um titular, faça três depósitos seguidos e chame o método para
exibir o saldo final.
 */
public class ContaSimples {
    String titular;
    double saldo;
    
    public void depositar(double valor){
        saldo += valor;
    }
    public void exibirSaldo(){
       
        System.out.printf("Saldo atual da conta: %.2f\n\n", saldo);    
    }
    
    public static void main(String args[]) {
        ContaSimples bradesco = new ContaSimples();
        
        bradesco.titular = "Lucas Luz da Silva";
        
        bradesco.depositar(450);
        bradesco.depositar(390.50);
        bradesco.depositar(1435.99);
        
        bradesco.exibirSaldo();
        
        
    }
}
