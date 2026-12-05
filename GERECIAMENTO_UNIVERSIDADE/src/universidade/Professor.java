package universidade;

import java.util.ArrayList;
import java.util.List;

public class Professor extends Pessoa{
	private int registro;
	private double salario;
	private List<Disciplina> disciplinas;
	
	public Professor ()
	{
		this.disciplinas = new ArrayList<Disciplina>();
	}

	
}
