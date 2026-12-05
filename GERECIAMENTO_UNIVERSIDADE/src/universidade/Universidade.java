package universidade;
import java.util.ArrayList;
import java.util.List;

public class Universidade {
	
	
	private List<Disciplina> disciplinas;
	private String nomeUniversidade;
	
	public Universidade()
	{
		this.disciplinas = new ArrayList<Disciplina>();
	}
	public void cadastrarDisciplina(Disciplina disciplina)
	{
		this.disciplinas.add(disciplina);
	}
	
	public List<Disciplina> getDisciplinas() {
		return disciplinas;
	}
	
	public void setDisciplinas(List<Disciplina> disciplinas) {
		this.disciplinas = disciplinas;
	}
	public String getNomeUniversidade() {
		return nomeUniversidade;
	}

	public void setNomeUniversidade(String nomeUniversidade) {
		this.nomeUniversidade = nomeUniversidade;
	}

	
}
