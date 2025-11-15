package fag.objetos;

public class Vinculo {
	private int idFun;
	private int idOb;

	public Vinculo() {
		// TODO Auto-generated constructor stub
	}
	public Vinculo(int idFun,int idOb) {
		setIdFun(idFun);
		setIdOb(idOb);
	}
	
	public int getIdFun() {
		return idFun;
	}

	public void setIdFun(int idFun) {
		this.idFun = idFun;
	}

	public int getIdOb() {
		return idOb;
	}

	public void setIdOb(int idOb) {
		this.idOb = idOb;
	}


}
