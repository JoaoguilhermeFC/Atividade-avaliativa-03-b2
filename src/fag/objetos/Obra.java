package fag.objetos;

public class Obra {
	private static int contador = 0;
	private int idObra;
	private String nome;
	private String endereco;
	private String dataini;
	private double custo;
	
	public Obra() {
		
	}
	
	public Obra(String nome ,String endereco, String dataini, double custo) {
		this.idObra = ++contador;
		setNome(nome);
		setEndereco(endereco);
		setDataini(dataini);
		setCusto(custo);
	}

	public int getId() {
		return idObra;
	}

	public String getNome() {

		return nome;

	}

	public void setNome(String nome) {
		if(nome !=null && !nome.isBlank()) {
			this.nome = nome;
		}
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		if(endereco !=null && !endereco.isBlank()) {
			this.endereco = endereco;
		}
	}

	public void setDataini(String dataini) {
		if(dataini !=null && !dataini.isBlank()) {

			this.dataini = dataini;
		}
	}

	public double getCusto() {
		return custo;
	}

	public void setCusto(double custo) {
		if(custo>0) {
			this.custo = custo;
		}
	}
	
	public void mostrarObras() {
		System.out.printf("Nome da obra: %s, Endereço: %s, Data de inicio da obra: %s, Custo estimado = R$ %.2f. \n",nome,endereco,dataini,custo);
	}

}
