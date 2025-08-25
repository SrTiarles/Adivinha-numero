import java.util.Scanner; // importa o scanner que vai ler o que lil bro digitar

public class VerificaNumero { // Definindo uma clase
    public static void main(String[] args) {  // Java vai começar a executar
        Scanner scanner = new Scanner(System.in); // cria um scanner importado em cima

        System.out.print("Vou adivinhar o número que você está pensando.\nDigite um número: "); // mostra uma mensagem
        
        try { // um bloco de tentativa, se tiver erro vai ir para catch
            int numero = scanner.nextInt(); // le o numero digitado
            System.out.println("Você pensou no número: " + numero); // Se tiver correto, vai por na tela o numero pensado
        } catch (Exception e) { // se der erro no Try, vem pra cá tratar o erro
            System.out.println("Você nem pensou em um número."); // caso o mano não colacar numero, tipo abc
        }

        scanner.close(); // descansar né, scanner não é de ferro (Fecha o scanner)
    }
}