package universidade;
import java.util.ArrayList;
import java.util.List;

public class Disciplina {
	private String nome_disciplina;
	private int codigo;
	private int carrga_horario;
	private List<Professor> professores;
	private List<Aluno> alunos;
	
	public Disciplina()
	{
		this.alunos = new ArrayList<Aluno>();
		this.professores = new ArrayList<Professor>();
	}
      public void matricularAluno(Aluno aluno)
      {
    	  this.alunos.add(aluno);
      }
      public void removerAluno(Aluno aluno)
      {
    	  
      }
      public void listarAluno(Aluno aluno)
      {
    	  
      }
      public void verificarMatricula(Aluno aluno)
      {
    	  
      }
      public void associarProfessor(Professor professor)
      {
    	  this.professores.add(professor);
      }
	public String getNome_disciplina() {
		return nome_disciplina;
	}
	public void setNome_disciplina(String nome_disciplina) {
		this.nome_disciplina = nome_disciplina;
	}
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public int getCarga_horario() {
		return carrga_horario;
	}
	public void setCarrga_horario(int carrga_horario) {
		this.carrga_horario = carrga_horario;
	}
	public List<Professor> getProfessores() {
		return professores;
	}
	public void setProfessores(List<Professor> professores) {
		this.professores = professores;
	}
	public List<Aluno> getAlunos() {
		return alunos;
	}
	public void setAlunos(List<Aluno> alunos) {
		this.alunos = alunos;
	}
      
      
}
