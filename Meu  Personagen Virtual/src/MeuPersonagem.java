
	import java.util.Scanner;

	public class MeuPersonagem {
	    public static void main(String[] args) {

	        Scanner entrada = new Scanner(System.in);

	        String nome;
	        String tipo;
	        String habilidade;
	        String objetivo;
	        String equipamento;
	        String Origem;
	        String Cor_Cabelo;
	        int idade;

	        System.out.println("=== MEU PERSONAGEM ===");

	        System.out.println("Qual e o nome do personagem?");
	        nome = entrada.nextLine();

	        System.out.println("Qual e sua profissao ou tipo?");
	        tipo = entrada.nextLine();

	        System.out.println("Quantos anos ele tem?");
	        idade = entrada.nextInt();
	        entrada.nextLine();

	        System.out.println("Qual e sua habilidade especial?");
	        habilidade = entrada.nextLine();

	        System.out.println("Qual e seu maior objetivo?");
	        objetivo = entrada.nextLine();
	        
	        System.out.println("Qual equipamento ele possui?");
	        equipamento = entrada.nextLine();
	        
	        System.out.println("Qual Origem ele tem?");
	        Origem = entrada.nextLine();
	        
	        System.out.println("Qual cor de cabelo?");
	        Cor_Cabelo = entrada.nextLine();

	        System.out.println("\n=== FICHA DO PERSONAGEM ===");

	        System.out.println("Nome: " + nome);
	        System.out.println("Profissao ou tipo: " + tipo);
	        System.out.println("Idade: " + idade + " anos");
	        System.out.println("Habilidade especial: " + habilidade);
	        System.out.println("Origem: "  + Origem);
	        System.out.println("Objetivo: " + objetivo);
	        System.out.println("Equipamento: " + equipamento);
	        System.out.println("Cor_Cabelo" + Cor_Cabelo);

	        System.out.println("\n=== MENSAGEM FINAL ===");

	        if (idade < 18) {
	            System.out.println(nome + " e um jovem explorador cheio de potencial!");
	        } else {
	            System.out.println(nome + " esta preparado para grandes missoes!");
	        }

	        entrada.close();
	    }
	}

