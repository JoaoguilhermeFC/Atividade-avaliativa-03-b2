package fag.objetos;

public class Funcionario {
	
	private static int contador = 0;
	private int idFuncionario;
	private String nome;
	private String cargo;
	private double salario;

	public Funcionario() {

	}
	public Funcionario(String nome,String cargo,double salario) {
		this.idFuncionario = ++contador;
		setNome(nome);
		setCargo(cargo);
		setSalario(salario);
		
	}

	public int getId() {
		return idFuncionario;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		if(cargo != null && !cargo.isBlank()) {
			this.cargo = cargo;
		}
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		if(salario>0) {
			this.salario = salario;
		}
	}
	public void mostrarFuncionarios() {
		System.out.printf("Nome do funcionário: %s, Cargo: %s, Salário: R$ %.2f. \n",nome,cargo,salario);
	}
}
