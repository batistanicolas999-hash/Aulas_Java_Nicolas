package universidade;

import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		Universidade universidade = new Universidade();
		
		System.out.println("Digite o nome da universidade");
		universidade.setNomeUniversidade(teclado.next());
		
		
		
		Professor professor = new Professor();
		
		System.out.println("Universidade "+universidade.getNomeUniversidade());
		
		Boolean menu = true;
		String respostaMenu;
		
		while(menu)
		{
			System.out.println("Digite 1 para cadastrar disciplina ou 0 para sair ");
			respostaMenu = teclado.next();
			
			if(respostaMenu.equals("1"))
			{
				Disciplina disciplina = new Disciplina();
				
				System.out.println("Digite o nome da disciplina");
				disciplina.setNome_disciplina (teclado.next());
				
				System.out.println("Digite o código da disciplina");
				disciplina.setCodigo(teclado.nextInt());
				
				System.out.println("Digite a carga horaria");
				disciplina.setCarrga_horario(teclado.nextInt());
				
				universidade.cadastrarDisciplina(disciplina);
			}
			else if(respostaMenu.equals("0"))
			{
				 menu = false;
			 }
			 else
			 {
				 System.out.println("Tecla invalida");
			 }
						
		}
		
		for(Disciplina disc : universidade.getDisciplinas())		
		{			
			System.out.println("Código: "+disc.getCodigo());
			System.out.println("Nome: "+disc.getNome_disciplina());
			System.out.println("Carga Horaria: "+disc.getCarga_horario());
		}
		
		
		teclado.close();
	}

}
