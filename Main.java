import java.util.Scanner;
public class Main {
    
        public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = scan.nextInt();
        String resultado = numero > 0 ? "Número positivo" : "Número negativo";
        System.out.println(resultado);

        System.out.println("Digite dois numeros: ");
        int numero1 = scan.nextInt();
        int numero2 = scan.nextInt();
        String resultado2 = numero1 == numero2 ? "Os números são iguais" : numero1 > numero2 ? "O primeiro número é maior" : "O segundo número é maior";
        System.out.println(resultado2);

        System.out.println("Escolha opção 1 ou 2: ");
        int opcao = scan.nextInt();

        if(opcao == 1){
            System.out.println("Digite o lado do quadrado: ");
            int lado = scan.nextInt();
            System.out.println("A área do quadrado é: " + (lado * lado));
        } else if(opcao == 2){
            System.out.println("Digite o raio do círculo: ");
            int raio = scan.nextInt();
            System.out.println("A área do círculo é: " + (3.14 * raio * raio));
        }

        System.out.println("Digite um número: ");
        int numero3 = scan.nextInt();
        for(int i = 1; i <= 10; i++ ){
            System.out.println(numero3 + " * " + i + " = " + (numero3 * i));
        }

        System.out.println ("Digite um número: ");
        int numero4 = scan.nextInt();
        String resultado3 = numero4 % 2 == 0 ? "Número par" : "Número ímpar";
        System.out.println(resultado3);

        System.out.println ("Digite um número: ");
        int numero5 = scan.nextInt();
        int fatorial = 1;
        for(int i = 1; i <= numero5; i++){
            fatorial = fatorial * i;
        }
        System.out.println("é " + fatorial);
        
        System.out.println ("Digite sua idade:");

        int idade = scan.nextInt();
        String resultado4 = idade < 18 ? "menor" : idade < 60 ? "adulto" : "velho";

        System.out.println(resultado4);
        
        int numero6 = scan.nextInt();
        int soma = 0;
        for(int i = 1; i <= numero6; i++){
            soma += 2 * i - 1;
        }
        System.out.println(soma);


        String[] nomes = new String[5];
        for(int i = 1; i <= 5; i++){
            System.out.println("Digite um nome: ");
            nomes[i] = scan.next();
        }
        System.out.println("Digite um ultimo nome: ");
        String ultimoNome = scan.next();
        for(int i = 1; i <= 5; i++){
            if(nomes[i].equals(ultimoNome)){
                System.out.println("O nome está na lista");
                break;
            }
        }
        
        String senha = "Java123";
        String senha1;
        System.out.println("Digite a senha: ");
        senha1 = scan.next();
        while(!senha1.equals(senha)){
            System.out.println("Senha incorreta, tente novamente: ");
            senha1 = scan.next();
        }
        System.out.println("Senha correta");

    }
}
